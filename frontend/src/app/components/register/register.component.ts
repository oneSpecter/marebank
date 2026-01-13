import { Component } from '@angular/core';
import { RouterLink } from '@angular/router';
import { AuthService } from '../../services/auth/auth.service';
import { Router } from '@angular/router';
import { FormsModule } from '@angular/forms';
import { NgForm } from '@angular/forms';
import { ModalBaseComponent } from '../shared/modal-base/modal-base.component';

@Component({
  selector: 'app-register',
  standalone: true,
  imports: [FormsModule, RouterLink, ModalBaseComponent],
  templateUrl: './register.component.html',
  styleUrls: ['./register.component.css']
})
export class RegisterComponent {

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
    private authService: AuthService,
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

    this.authService.register({
      nome: this.nome,
      cognome: this.cognome,
      email: this.email,
      dataNascita: this.dataNascita,
      password: this.password
    }).subscribe({
      next: () => {
        this.apriDialog('Registrazione riuscita', 'Registrazione avvenuta con successo', () => {
          this.router.navigate(['/login']);
        });
      },
      error: (err) => {
        this.apriDialog('Errore', 'Errore durante la registrazione.');
        console.error(err);
      }
    });
  }
}
