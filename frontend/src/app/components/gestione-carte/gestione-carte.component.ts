import { Component, OnInit } from '@angular/core';
import { MainService } from '../../services/main/main.service';
import { CartaPagamento } from '../../models/carta-pagamento.model';
import { CommonModule } from '@angular/common';
import { ModalBaseComponent } from '../shared/modal-base/modal-base.component';


@Component({
  selector: 'app-gestione-carte',
  standalone: true,
  imports: [CommonModule, ModalBaseComponent],
  templateUrl: './gestione-carte.component.html',
  styleUrl: './gestione-carte.component.css'
})
export class GestioneCarteComponent implements OnInit {

  carte: CartaPagamento[] = [];
  loading: boolean = true;
  showDeleteDialog: boolean = false;
  cartaSelezionata: CartaPagamento | null = null;

  constructor(
    private mainService: MainService
  ) { }

  ngOnInit(): void {
    this.caricaCarte();
  }

  caricaCarte() {
    this.mainService.getCarteByUtente().subscribe({
      next: (lista) => {
        this.carte = lista;
        this.loading = false;
      },
      error: err => {
        console.log("Errore caricamento carte:", err);
        this.loading = false;
      }
    });
  }

  openDeleteDialog(carta: CartaPagamento) {
    this.cartaSelezionata = carta;
    this.showDeleteDialog = true;
  }

  eliminaCarta() {
    if (!this.cartaSelezionata) return;

    this.mainService.deleteCarta(this.cartaSelezionata.id).subscribe({
      next: () => {
        this.caricaCarte();
        this.mainService.cartaEliminata$.next();
        this.showDeleteDialog = false;
      },
      error: err => console.log("Errore eliminazione:", err)
    });
  }
}
