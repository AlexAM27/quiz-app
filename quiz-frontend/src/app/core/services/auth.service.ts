import { HttpClient } from '@angular/common/http';
import { inject, Injectable } from '@angular/core';
import { Observable, tap } from 'rxjs';
import { AuthResponse, LoginRequest } from './models/auth.model';

@Injectable({
  providedIn: 'root',
})
export class AuthService {
  private httpClient = inject(HttpClient);
  private baseUrl: string = 'api/auth';

  login(requestBody: LoginRequest): Observable<AuthResponse> {
    const url = `${this.baseUrl}/login`;
    return this.httpClient
      .post<AuthResponse>(url, requestBody)
      .pipe(tap((response) => this.saveSession(response)));
  }

  private saveSession(response: AuthResponse) {
    localStorage.setItem('token', response.token);
    localStorage.setItem('username', response.username);
    localStorage.setItem('role', response.role);
  }

  getToken(): string | null {
    return localStorage.getItem('token');
  }

  getUsername(): string | null {
    return localStorage.getItem('username');
  }

  getRole(): string | null {
    return localStorage.getItem('roel');
  }

  isAdmin(): boolean {
    return this.getRole() === 'ADMIN';
  }

  isLogedIn(): boolean {
    return !!this.getToken();
  }

  logout() {
    localStorage.clear();
  }
}
