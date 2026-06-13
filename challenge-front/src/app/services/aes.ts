import { HttpClient } from '@angular/common/http';
import { Injectable, inject } from '@angular/core';

@Injectable({
  providedIn: 'root',
})
export class Aes {

  private http = inject(HttpClient);

  private apiUrl =
    'http://localhost:8080/api/v1/aes';

  encrypt(text: string) {
    return this.http.get(
      `${this.apiUrl}/encrypt`,
      {
        params: { text },
        responseType: 'text'
      }
    );
  }
}