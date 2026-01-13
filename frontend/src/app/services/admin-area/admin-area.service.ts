import { Injectable } from '@angular/core';
import { Router } from '@angular/router';
import { AuthService } from '../auth/auth.service';
import { HttpClient} from '@angular/common/http';
import { Utente } from '../../models/Utente.model';
import { TipologiaCarta } from '../../models/tipologia-carta.model';
import { TransazioneUtenteDTO } from '../../models/transazione-utente.dto';
import { CarteEmailDTO } from '../../models/CarteEmail.dto';
import { Observable } from 'rxjs';

@Injectable({
  providedIn: 'root'
})

export class AdminAreaService {

  private apiUrlAdmin = 'http://localhost:8080/admin';
  private apiUrl = 'http://localhost:8080/api';

  constructor(
    private http: HttpClient,
    private authService: AuthService,
    private router: Router
  ) { }

  //go to admin area
  goToAdminArea() {
    this.router.navigate(['/admin-area']);
  }

  //check se user è ADMIN
  isAdmin(): boolean {
    const user = this.authService.getCurrentUser();
    return user?.roles?.includes('ROLE_ADMIN') ?? false; //?? usa il valore a sinistra se !null | undefined altrimenti false
  }

  //CRUD UTENTI
  getAllUsers() {
    return this.http.get<Utente[]>(`${this.apiUrl}/utenti/all`, {
      withCredentials: true
    });
  }

  postModificaUtente(idUtente: number, utente: Utente) {
    return this.http.put<Utente>(`${this.apiUrl}/utenti/update/${idUtente}`, utente, {
      withCredentials: true
    });
  }

  eliminaUtente(idUtente: number) {
    return this.http.delete<void>(`${this.apiUrl}/utenti/delete/${idUtente}`, {
      withCredentials: true,
      observe: 'response'
    });
  }

  //CRUD TRANSAZIONI
  getAllTransazioni() {
    return this.http.get<TransazioneUtenteDTO[]>(`${this.apiUrl}/trans/all`, {
      withCredentials: true
    });
  }

  //CRUD CARTE
  getAllCarte() {
    return this.http.get<CarteEmailDTO[]>(`${this.apiUrl}/carte/all`, {
      withCredentials: true
    });
  }

  //CRUD TIPOLOGIE CARTE
  getAllTipologie() {
    return this.http.get<TipologiaCarta[]>(`${this.apiUrl}/tipologiaCarte/all`, {
      withCredentials: true
    });
  }

  postCreateTipologia(tipologia: TipologiaCarta) {
    return this.http.post<TipologiaCarta>(`${this.apiUrl}/tipologiaCarte/post/create`, tipologia, {
      withCredentials: true
    });
  }

  postModificaTipologia(idTipologia: number, tipologia: TipologiaCarta) {
    return this.http.put<TipologiaCarta>(`${this.apiUrl}/tipologiaCarte/update/${idTipologia}`, tipologia, {
      withCredentials: true
    });
  }

  //CRUD ADMIN
  postCreaAdmin(data: Omit<Utente, 'id'>): Observable<{ message: string }> {
    return this.http.post<{ message: string }>(
      `${this.apiUrlAdmin}/create-admin`,
      data,
      { withCredentials: true }
    );
  }

  getAllAdmin() {
    return this.http.get<Utente[]>(`${this.apiUrlAdmin}/get/all`, {
      withCredentials: true
    });
  }
}
