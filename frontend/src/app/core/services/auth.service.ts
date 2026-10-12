import { Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { BehaviorSubject, Observable, tap, of } from 'rxjs';
import { map, catchError } from 'rxjs/operators';
import { AuthResponse, LoginRequest, RegisterRequest } from '../models/auth.model';

@Injectable({
  providedIn: 'root'
})
export class AuthService {
  private apiUrl = 'http://localhost:9090/api/auth';
  private tokenKey = 'auth_token';
  private userSubject = new BehaviorSubject<AuthResponse | null>(this.getUserFromStorage());

  public user$ = this.userSubject.asObservable();

  constructor(private http: HttpClient) {}

  register(request: RegisterRequest): Observable<AuthResponse> {
    return this.http.post<AuthResponse>(`${this.apiUrl}/register`, request).pipe(
      tap(response => this.handleAuthSuccess(response))
    );
  }

  login(request: LoginRequest): Observable<AuthResponse> {
    return this.http.post<AuthResponse>(`${this.apiUrl}/login`, request).pipe(
      tap(response => this.handleAuthSuccess(response))
    );
  }

  logout(): void {
    localStorage.removeItem(this.tokenKey);
    this.userSubject.next(null);
  }

  getToken(): string | null {
    return localStorage.getItem(this.tokenKey);
  }

  isAuthenticated(): boolean {
    return !!this.getToken();
  }

  getCurrentUser(): AuthResponse | null {
    return this.userSubject.value;
  }

  getCustomerId(): Observable<number | null> {
    const user = this.getCurrentUser();
    if (!user || !user.email) {
      return of(null);
    }

    // Pobierz customer po email
    return this.http.get<any>(`http://localhost:9090/api/customers/email/${user.email}`).pipe(
      map(customer => customer?.id || null),
      catchError(() => of(null))
    );
  }

  private handleAuthSuccess(response: AuthResponse): void {
    localStorage.setItem(this.tokenKey, response.token);
    this.userSubject.next(response);
  }

  private getUserFromStorage(): AuthResponse | null {
    const token = this.getToken();
    if (!token) return null;

    // W prawdziwej aplikacji dekodowalibyśmy JWT token
    // Na potrzeby demo zwracamy null - user zostanie załadowany przy logowaniu
    return null;
  }
}
