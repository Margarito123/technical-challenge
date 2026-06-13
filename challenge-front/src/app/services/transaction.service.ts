import { HttpClient } from '@angular/common/http';
import { Injectable, inject } from '@angular/core';

import { TransactionRequest } from '../models/transaction-request';
import { TransactionResponse } from '../models/transaction-response';
import { PageResponse } from '../models/page-response';
import { TransactionDetail } from '../models/transaction-detail';

@Injectable({
  providedIn: 'root',
})
export class TransactionService {

  private http = inject(HttpClient);

  private apiUrl =
    'http://localhost:8080/api/v1/transactions';

  create(
    request: TransactionRequest
  ) {
    return this.http.post<TransactionResponse>(
      this.apiUrl,
      request
    );
  }

  findAll(
    page: number,
    size: number,
    sortBy: string,
    direction: string
  ) {
    return this.http.get<PageResponse<TransactionDetail>>(
      this.apiUrl,
      {
        params: {
          page,
          size,
          sortBy,
          direction
        }
      }
    );
  }
}