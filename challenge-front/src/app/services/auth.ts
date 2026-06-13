import { HttpClient } from '@angular/common/http';
import { Injectable, inject } from '@angular/core';

import { LoginRequest } from '../models/login-request';
import { LoginResponse } from '../models/login-response';

@Injectable({
  providedIn: 'root'
})
export class Auth {

  private http = inject(HttpClient);

  private apiUrl =
    'http://localhost:8080/api/v1/auth';

  login(
    request: LoginRequest
  ) {

    return this.http.post<LoginResponse>(
      `${this.apiUrl}/login`,
      request
    );
  }
}