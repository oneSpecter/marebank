import { Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { UtenteCarteDTO } from '../../models/utente-carte.dto';
import { CartaPagamento } from '../../models/carta-pagamento.model';
import { TipologiaCarta } from '../../models/tipologia-carta.model';
import { Transazione } from '../../models/transazione.model';
import { map, Subject } from 'rxjs';
import { TransazioneUtenteDTO } from '../../models/transazione-utente.dto';

@Injectable({
  providedIn: 'root'
})

export class MainService {

  constructor(
    private http: HttpClient
  ) { }

  private apiUrlAuth = 'http://localhost:8080/auth/me';
  private apiUrlApi = 'http://localhost:8080/api';

  cartaCreata$ = new Subject<void>();
  cartaEliminata$ = new Subject<void>();

  getHomeUtente() { //api/carte
    return this.http.get<UtenteCarteDTO>(`${this.apiUrlAuth}/carte`, { withCredentials: true });
  };

  getCarteByUtente() { //api/carte/get/userID/
    return this.http.get<CartaPagamento[]>(`${this.apiUrlApi}/carte/get/userID`, { withCredentials: true });
  }

  deleteCarta(id: number) {
    return this.http.delete(`${this.apiUrlApi}/carte/delete/${id}`, { withCredentials: true });
  }

  getCartaById(id: number) { //api/carte/get/{id}
    return this.http.get<CartaPagamento>(`${this.apiUrlApi}/carte/get/${id}`, { withCredentials: true });
  }

  getTipologiaByNome(nome: string) { //api/tipologiaCarte/get/nome/{nome}
    return this.http.get<TipologiaCarta>(`${this.apiUrlApi}/tipologiaCarte/get/nome/${nome}`, { withCredentials: true });
  }

  getTransazioniByCarta(idCarta: number) {
    return this.http.get<Transazione[]>(`${this.apiUrlApi}/trans/get/cartaId/${idCarta}`, { withCredentials: true })
      .pipe(
        map(transazioni =>
          transazioni.map(t => {
            const totale = t.importo < 0
              ? t.importo + t.commissione   // importo negativo + commissione
              : t.importo;                   // entrata = solo importo

            return {
              ...t, //spread operator per mantenere le altre proprietà
              data: this.cleanDate(t.dataTransazione), //ex dataTransazione
              totaleMovimento: totale
            };
          })
        )
      );
  }

  getTipologieCarte() { //api/tipologiaCarte/all
    return this.http.get<TipologiaCarta[]>(`${this.apiUrlApi}/tipologiaCarte/all`, { withCredentials: true });
  }

  getMovimentiUtente() {
    return this.http.get<Transazione[]>(`${this.apiUrlApi}/trans/get/movimenti`, { withCredentials: true })
      .pipe(
        map(transazioni => //creo una nuova lista
          transazioni.map(t => ({
            ...t, //spread operator -> copia tutte le propieta dell'oggetto
            data: this.cleanDate(t.dataTransazione) //crea nuova propieta data che è la formattazione di dataTransazione
          }))
        )
      );
  }

  postCreaCarta(tipologia: string) {
    return this.http.post<CartaPagamento>(`${this.apiUrlApi}/carte/create`,
      { tipologia },
      { withCredentials: true }
    );
  }

  private cleanDate(date: string): string {
    if (!date) return '';

    const cleanDate = date.split('.')[0];

    return cleanDate.replace('T', ' ');
  }
}
