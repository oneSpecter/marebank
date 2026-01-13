import { Component } from '@angular/core';
import { FormsModule } from '@angular/forms';
import { RouterLink, Router } from '@angular/router';
import { AuthService } from '../../services/auth/auth.service';
import { NgForm } from '@angular/forms';
import { ModalBaseComponent } from '../shared/modal-base/modal-base.component';

@Component({
  selector: 'app-login',
  standalone: true,
  imports: [FormsModule, RouterLink, ModalBaseComponent],
  templateUrl: './login.component.html',
  styleUrls: ['./login.component.css']
})
export class LoginComponent {

  email = '';
  password = '';
  dialogVisibile = false;
  dialogTitolo = '';
  dialogMessaggio = '';

  constructor(
    private authService: AuthService,
    private router: Router
  ) { }

  apriDialog(titolo: string, messaggio: string) {
    this.dialogTitolo = titolo;
    this.dialogMessaggio = messaggio;
    this.dialogVisibile = true;
  }

  chiudiDialog() {
    this.dialogVisibile = false;
  }

  onLogin(form: NgForm) {
    if (form.invalid) {
      form.control.markAllAsTouched();
      this.apriDialog('Campi mancanti', 'Compila correttamente i campi!');
      return;
    }

    this.authService.login({
      email: this.email,
      password: this.password
    })
      .subscribe({
        next: () => {
          this.router.navigate(['/home']);
        },
        error: () => {
          this.apriDialog('Accesso non riuscito', 'Email o password errati');
        }
      });
  }
}
