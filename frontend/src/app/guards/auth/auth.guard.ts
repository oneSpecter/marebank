import { Router } from '@angular/router';
import { CanActivate } from '@angular/router';
import { AuthService } from '../../services/auth/auth.service';
import { catchError, map } from 'rxjs/operators';
import { of } from 'rxjs';
import { Injectable } from '@angular/core';

@Injectable({
  providedIn: 'root'
})
export class AuthGuard implements CanActivate {

  constructor(
    private authService: AuthService,
    private router: Router
  ) {}

  canActivate() {
    return this.authService.checkSession().pipe(
      map((res: any) => {

        if (res.authenticated === true) {
          return true;
        }

        this.router.navigate(['/login']);
        return false;
      }),

      catchError(() => {
        this.router.navigate(['/login']);
        return of(false);
      })
    );
  }
}
