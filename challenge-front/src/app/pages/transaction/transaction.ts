import { CommonModule } from '@angular/common';
import { Component, OnInit, inject } from '@angular/core';
import {
  FormBuilder,
  ReactiveFormsModule,
  Validators
} from '@angular/forms';

import { TransactionService } from '../../services/transaction.service';
import { Aes } from '../../services/aes';
import { TransactionResponse } from '../../models/transaction-response';
import { TransactionDetail } from '../../models/transaction-detail';

@Component({
  selector: 'app-transaction',
  imports: [
    CommonModule,
    ReactiveFormsModule
  ],
  templateUrl: './transaction.html',
  styleUrl: './transaction.css'
})
export class Transaction implements OnInit {

  private fb = inject(FormBuilder);
  private transactionService = inject(TransactionService);
  private aes = inject(Aes);

  response?: TransactionResponse;
  transactions: TransactionDetail[] = [];

  errorMessage = '';
  successMessage = '';
  tableErrorMessage = '';

  page = 0;
  size = 5;
  sortBy = 'id';
  direction = 'desc';

  totalPages = 0;
  totalElements = 0;

  form = this.fb.group({
    operacion: [
      '',
      [
        Validators.required,
        Validators.pattern(/^[a-zA-ZáéíóúÁÉÍÓÚñÑ ]+$/)
      ]
    ],
    importe: [
      '',
      [
        Validators.required,
        Validators.pattern(/^\d+(\.\d{1,2})?$/)
      ]
    ],
    cliente: [
      '',
      [
        Validators.required,
        Validators.pattern(/^[a-zA-ZáéíóúÁÉÍÓÚñÑ ]+$/)
      ]
    ],
    secreto: ['', Validators.required]
  });

  ngOnInit(): void {
    this.loadTransactions();
  }

  save(): void {
    this.errorMessage = '';
    this.successMessage = '';

    if (this.form.invalid) {
      this.form.markAllAsTouched();
      return;
    }

    const rawSecret = this.form.value.secreto ?? '';

    this.aes.encrypt(rawSecret).subscribe({
      next: encryptedSecret => {
        const request = {
          operacion: this.form.value.operacion ?? '',
          importe: this.form.value.importe ?? '',
          cliente: this.form.value.cliente ?? '',
          secreto: encryptedSecret
        };

        this.transactionService.create(request).subscribe({
          next: response => {
            this.response = response;
            this.successMessage = 'Transacción registrada exitosamente.';
            this.errorMessage = '';

            this.form.reset({
              operacion: '',
              importe: '',
              cliente: '',
              secreto: ''
            });

            this.page = 0;
            this.loadTransactions();
          },
          error: err => {
            console.error(err);
            this.successMessage = '';

            if (err.error?.details && Array.isArray(err.error.details)) {
              this.errorMessage = err.error.details.join(' | ');
            } else {
              this.errorMessage = 'No fue posible registrar la transacción.';
            }
          }
        });
      },
      error: err => {
        console.error(err);
        this.successMessage = '';
        this.errorMessage = 'No fue posible cifrar el secreto.';
      }
    });
  }

  loadTransactions(): void {
    this.tableErrorMessage = '';

    this.transactionService
      .findAll(this.page, this.size, this.sortBy, this.direction)
      .subscribe({
        next: pageResponse => {
          this.transactions = pageResponse.content;
          this.totalPages = pageResponse.totalPages;
          this.totalElements = pageResponse.totalElements;
        },
        error: err => {
          console.error(err);
          this.tableErrorMessage = 'No fue posible consultar las transacciones.';
        }
      });
  }

  previousPage(): void {
    if (this.page > 0) {
      this.page--;
      this.loadTransactions();
    }
  }

  nextPage(): void {
    if (this.page + 1 < this.totalPages) {
      this.page++;
      this.loadTransactions();
    }
  }

  changePageSize(event: Event): void {
    const value = (event.target as HTMLSelectElement).value;

    this.size = Number(value);
    this.page = 0;

    this.loadTransactions();
  }
}