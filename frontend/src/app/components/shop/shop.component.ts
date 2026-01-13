import { Component, OnInit } from '@angular/core';
import { CommonModule } from '@angular/common';
import { FormsModule } from '@angular/forms';
import { MerchItem } from '../../models/merch-item.model';
import { CartaPagamento } from '../../models/carta-pagamento.model';
import { MainService } from '../../services/main/main.service';
import { ShopService } from '../../services/shop/shop.service';
import { CreaTransazioneDTO } from '../../models/crea-trans.dto';

@Component({
  selector: 'app-shop',
  standalone: true,
  imports: [CommonModule, FormsModule],
  templateUrl: './shop.component.html',
  styleUrls: ['./shop.component.css']
})

export class ShopComponent implements OnInit {

  merch: MerchItem[] = [
    {
      id: 1,
      nome: "Felpa MareBank Edition",
      prezzo: 49.90,
      descrizione: "Comfort premium, logo MareBank ricamato.",
      img: "/merch/felpa.png"
    },
    {
      id: 2,
      nome: "Tazza MareBank",
      prezzo: 14.90,
      descrizione: "Tazza in ceramica ufficiale.",
      img: "/merch/tazza.png"
    },
    {
      id: 3,
      nome: "Sberretto MareBank",
      prezzo: 24.99,
      descrizione: "Elegante, minimalista, brand premium.",
      img: "/merch/cappello.png"
    },
    {
      id: 4,
      nome: "Borraccia MareBank Steel",
      prezzo: 29.90,
      descrizione: "Borraccia termica in acciaio, logo inciso MareBank.",
      img: "/merch/borraccia.png"
    },
    {
      id: 5,
      nome: "Portachiavi MareBank Metal",
      prezzo: 9.99,
      descrizione: "Portachiavi elegante in metallo satinato.",
      img: "/merch/portachiavi.png"
    }
  ];

  //per adesso da frontend
  merchComprati: MerchItem[] = [];
  carteUtente: CartaPagamento[] = [];
  cartaSelezionata: number | null = null;

  selected: MerchItem | null = null;
  messaggio: string = '';

  constructor(
    private shopService: ShopService,
    private mainService: MainService
  ) { }

  ngOnInit(): void {
    this.caricaCarteUtente();
  }

  caricaCarteUtente() {
    this.mainService.getCarteByUtente().subscribe({
      next: data => {
        this.carteUtente = data ?? [];
      },
      error: err => console.error('Errore caricamento carte', err)
    });
  }

  seleziona(item: MerchItem) {
    this.selected = item;
    this.messaggio = '';
  }

  acquista() {
    console.log('Carta selezionata:', this.cartaSelezionata);
    if (!this.selected || !this.cartaSelezionata) return;

    const dto: CreaTransazioneDTO = {
      id: 0,
      importo: -Math.abs(this.selected.prezzo),
      idCarta: this.cartaSelezionata,
      descrizione: `Acquisto ${this.selected.nome}`
    };

    console.log('DTO Transazione:', dto);

    this.shopService.transazione(dto).subscribe({
      next: () => {
        this.messaggio = "Pagamento effettuato con successo! 🎉";

        this.merchComprati.push(this.selected!);
        console.log('Merch dopo acquisto:', this.merchComprati);

        this.selected = null;
        this.cartaSelezionata = null;
        this.caricaCarteUtente();
      },
      error: () => {
        this.messaggio = "Errore nel pagamento. Controlla la carta.";
      }
    });
  }

  vendi() {
    if (!this.selected || !this.cartaSelezionata) return;

    const dto: CreaTransazioneDTO = {
      id: 0,
      importo: Math.abs(this.selected.prezzo - 12.00),
      idCarta: this.cartaSelezionata,
      descrizione: `Vendita ${this.selected.nome}`
    };

    console.log('DTO Transazione:', dto);

    this.shopService.transazione(dto).subscribe({
      next: () => {
        this.messaggio = "Vendita effettuata con successo! 🎉";

        this.merchComprati = this.merchComprati.filter(item => item.id !== this.selected!.id);
        console.log('Merch dopo vendita:', this.merchComprati);
        this.selected = null;
        this.cartaSelezionata = null;
        this.caricaCarteUtente();
      },
      error: () => {
        this.messaggio = "Errore nella vendita. Controlla la carta.";
      }
    });
  }
}
