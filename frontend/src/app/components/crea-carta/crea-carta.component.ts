import { Component, OnInit } from '@angular/core';
import { CurrencyPipe } from '@angular/common';
import { FormsModule } from '@angular/forms';
import { MainService } from '../../services/main/main.service';
import { TipologiaCarta } from '../../models/tipologia-carta.model';
import { CartaPagamento } from '../../models/carta-pagamento.model';
import { RouterLink } from '@angular/router';
import { ModalBaseComponent } from '../shared/modal-base/modal-base.component';

@Component({
  selector: 'app-crea-carta',
  standalone: true,
  imports: [CurrencyPipe, FormsModule, RouterLink, ModalBaseComponent],
  templateUrl: './crea-carta.component.html',
  styleUrls: ['./crea-carta.component.css']
})
export class CreaCartaComponent implements OnInit {

  constructor(private mainService: MainService) { }

  tipologie: TipologiaCarta[] = [];
  tipologiaSelezionata: string = "";

  cartaCreata: CartaPagamento | null = null;

  error = '';
  dialogVisibile = false;
  dialogTitolo = '';
  dialogMessaggio = '';
  dialogOnClose: (() => void) | null = null;

  ngOnInit(): void {
    this.mainService.getTipologieCarte().subscribe({
      next: (res: TipologiaCarta[]) => {
        this.tipologie = res;
      },
      error: err => console.error("Errore richiesta tipologie:", err)
    });
  }

  mostraConferma = false;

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

  apriConferma() {
    if (!this.tipologiaSelezionata) {
      this.apriDialog('Seleziona una tipologia', 'Devi scegliere una tipologia prima di procedere.');
      return;
    }
    this.cartaCreata = null;
    this.mostraConferma = true;
  }

  creaCarta() {
    if (!this.tipologiaSelezionata) {
      this.apriDialog('Seleziona una tipologia', 'Devi scegliere una tipologia prima di procedere.');
      return;
    }

    this.mainService.postCreaCarta(this.tipologiaSelezionata).subscribe({
      next: (carta) => {
        this.cartaCreata = carta;
        console.log("Carta aggiunta:", carta);
        this.mainService.cartaCreata$.next();
        this.mostraConferma = false;
      },
      error: ( )=> {
        this.error = 'Limite di 4 carte raggiunto';
        this.mostraConferma = false;
        this.apriDialog('Limite raggiunto', this.error);
      }
    });
  }
}
