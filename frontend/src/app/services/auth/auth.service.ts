import { HttpClient } from '@angular/common/http';
import { Injectable } from '@angular/core';
import { Router } from '@angular/router';
import { Observable, tap, switchMap } from 'rxjs';
import { Utente } from '../../models/Utente.model';

@Injectable({
  providedIn: 'root'
})
export class AuthService {

  private backendUrl = 'http://localhost:8080/auth';
  private user: any = null;

  constructor(
    private http: HttpClient,
    private router: Router
  ) { }

  //getters

  isLoggedIn(): boolean {
    return this.user !== null;
  }

  isAdmin(): boolean {
    return this.user?.roles?.includes("ROLE_ADMIN");
  }

  hasRole(role: string): boolean {
    return this.user?.roles?.includes(role);
  }

  getCurrentUser() {
    return this.user;
  }

  getCountCarteUtente(): Observable<number> {
    return this.http.get<number>(`${this.backendUrl}/count_carte`, {withCredentials: true});
  }

  //check session
  checkSession(): Observable<any> {
    return this.http.get<any>(`${this.backendUrl}/check`, { withCredentials: true })
      .pipe(
        tap((res: any) => {
          if (res.authenticated) {
            this.user = {
              username: res.username,
              nome: res.nome,
              cognome: res.cognome,
              roles: res.roles
            };
          } else {
            this.user = null;
          }
        })
      );
  }

  //login
  login(data: Pick<Utente, 'email' | 'password'>): Observable<any> {
    return this.http.post<any>(
      `${this.backendUrl}/login`,
      data,
      { withCredentials: true }
    ).pipe(
      switchMap(() => this.checkSession()) // <--- carica utente dopo login
    );
  }


  //logout
  logout(): void {
    this.http.get(`${this.backendUrl}/logout`, { withCredentials: true })
      .subscribe(() => {
        this.user = null;
        this.router.navigate(['/login']);
      });
  }

  //register
  register(data: Omit<Utente, 'id'>): Observable<{ message: string }> {
    return this.http.post<{ message: string }>(
      `${this.backendUrl}/register`,
      data,
      { withCredentials: true }
    );
  }
}
