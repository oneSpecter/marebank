import { Component, OnInit } from '@angular/core';
import { AuthService } from '../../services/auth/auth.service';
import { AdminAreaService } from '../../services/admin-area/admin-area.service';
import { CommonModule } from '@angular/common';
import { MainService } from '../../services/main/main.service';
import { Router, RouterLink } from '@angular/router';
import { UtenteCarteDTO } from '../../models/utente-carte.dto';
import { ModalBaseComponent } from '../shared/modal-base/modal-base.component';

@Component({
  selector: 'app-home',
  standalone: true,
  imports: [CommonModule, RouterLink, ModalBaseComponent],
  templateUrl: './home.component.html',
  styleUrl: './home.component.css'
})

export class HomeComponent implements OnInit {

  constructor(
    private authService: AuthService,
    public adminAreaService: AdminAreaService,
    public mainService: MainService,
    public router: Router
  ) {}

  home: UtenteCarteDTO | null = null;
  dialogVisibile = false;
  dialogTitolo = '';
  dialogMessaggio = '';

  ngOnInit(): void {
    this.mainService.getHomeUtente().subscribe({
      next: (data) => {
        this.home = data;
      },
      error: (err) => console.error("ERRORE CARICAMENTO HOME:", err)
    });
  }

  goToCarta(idCarta: number) {
    this.router.navigate(['/carta', idCarta]);
  }

  apriDialog(titolo: string, messaggio: string) {
    this.dialogTitolo = titolo;
    this.dialogMessaggio = messaggio;
    this.dialogVisibile = true;
  }

  chiudiDialog() {
    this.dialogVisibile = false;
  }

  logout() {
    this.authService.logout();
  }

  goToAdminArea() {
    if (this.adminAreaService.isAdmin()) {
      this.adminAreaService.goToAdminArea();
    }
  }

  get isAdmin(): boolean {
    return this.adminAreaService.isAdmin();
  }

  get currentUser() {
    return this.authService.getCurrentUser();
  }

  mammt() {
    this.apriDialog('Info', 'mamt');
  }
}
