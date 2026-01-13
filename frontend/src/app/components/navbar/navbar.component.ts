import { Component, OnInit } from '@angular/core';
import { AuthService } from '../../services/auth/auth.service';
import { RouterLink } from '@angular/router';
import { MainService } from '../../services/main/main.service';

@Component({
  selector: 'app-navbar',
  standalone: true,
  imports: [RouterLink],
  templateUrl: './navbar.component.html',
  styleUrls: ['./navbar.component.css']
})
export class NavbarComponent implements OnInit {

  constructor(
    public authService: AuthService,
    public mainService: MainService
  ) { }

  menuAperto: boolean = false;
  countCarteUtente: number = 0;
  countMovimenti: number = 0;

  ngOnInit() {
    this.loadData();

    this.mainService.cartaCreata$.subscribe(() => {
      this.loadData();
    });

    this.mainService.cartaEliminata$.subscribe(() => {
      this.loadData();
    });
  }

  private loadData() {
    //if (!this.authService.isLoggedIn()) return; implementare il lazy.loading

    this.authService.getCountCarteUtente().subscribe(count => {
      this.countCarteUtente = count;
    });

    this.mainService.getMovimentiUtente().subscribe(movimenti => {
      this.countMovimenti = movimenti.length;
    });
  }

  toggleMenu() {
    this.menuAperto = !this.menuAperto;
  }

  logout() {
    this.authService.logout();
  }

  get isAdmin(): boolean {
    return this.authService.getCurrentUser()?.roles?.includes("ROLE_ADMIN") ?? false;
  }

  get isLoggedIn(): boolean {
    return this.authService.isLoggedIn();
  }

  get username(): string {
    return this.authService.getCurrentUser()?.username ?? '';
  }
}
