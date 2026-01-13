import { Component } from '@angular/core';
import { AdminAreaService } from '../../../services/admin-area/admin-area.service';
import { FormsModule, NgForm } from '@angular/forms';
import { Router } from '@angular/router';
import { ModalBaseComponent } from '../../shared/modal-base/modal-base.component';

@Component({
  selector: 'app-crea-admin',
  imports: [FormsModule, ModalBaseComponent],
  templateUrl: './crea-admin.component.html',
  styleUrl: './crea-admin.component.css'
})
export class CreaAdminComponent {

  nome = '';
  cognome = '';
  email = '';
  dataNascita = '';
  password = '';
  dialogVisibile = false;
  dialogTitolo = '';
  dialogMessaggio = '';
  dialogOnClose: (() => void) | null = null;

  constructor(
    private adminAreaService: AdminAreaService,
    private router: Router
  ) { }

  apriDialog(titolo: string, messaggio: string, onClose?: () => void) {
    this.dialogTitolo = titolo;
    this.dialogMessaggio = messaggio;
    this.dialogOnClose = onClose ?? null;
    this.dialogVisibile = true;
  }

  chiudiDialog() {
    this.dialogVisibile = false;
    if (this.dialogOnClose) {
      this.dialogOnClose();
      this.dialogOnClose = null;
    }
  }

  onRegister(form: NgForm) {
    if (form.invalid) {
      form.control.markAllAsTouched();
      this.apriDialog('Campi mancanti', 'Compila correttamente tutti i campi!');
      return;
    }

    this.adminAreaService.postCreaAdmin({
      nome: this.nome,
      cognome: this.cognome,
      email: this.email,
      dataNascita: this.dataNascita,
      password: this.password
    }).subscribe({
      next: () => {
        this.apriDialog('Admin creato', 'Admin creato con successo', () => {
          this.router.navigate(['/admin-area']);
        });
      },
      error: (err) => {
        this.apriDialog('Errore', 'Errore durante la registrazione.');
        console.error(err);
      }
    });
  }

}
