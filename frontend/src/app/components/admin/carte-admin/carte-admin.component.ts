import { Component, OnInit } from '@angular/core';
import { CommonModule } from '@angular/common';
import { FormsModule } from '@angular/forms';
import { AdminAreaService } from '../../../services/admin-area/admin-area.service';
import { CarteEmailDTO } from '../../../models/CarteEmail.dto';

@Component({
  selector: 'app-carte-admin',
  standalone: true,
  imports: [CommonModule, FormsModule],
  templateUrl: './carte-admin.component.html',
  styleUrls: ['./carte-admin.component.css']
})
export class CarteAdminComponent implements OnInit {

  carte: CarteEmailDTO[] = [];

  // 🔍 Filtri
  filtroIdUtente: string = '';
  filtroIdCarta: string = '';
  filtroTipo: string = '';
  filtroScadenza: string = '';

  tipologie: string[] = [];

  // 🔢 IMPAGINAZIONE
  page = 1;
  pageSize = 10;

  constructor(private adminAreaService: AdminAreaService) {}

  ngOnInit(): void {
    this.caricaTutte();
  }

  // Carica TUTTE le carte
  caricaTutte(): void {
    this.adminAreaService.getAllCarte().subscribe({
      next: data => {
        this.carte = data ?? [];
        this.page = 1;
        this.estraiTipologie();
      },
      error: () => console.error('ERRORE CARICAMENTO CARTE')
    });
  }

  // Ottiene l'elenco delle tipologie presenti
  estraiTipologie(): void {
    const setTipo = new Set<string>();
    this.carte.forEach(c => {
      if (c.nometipologia) setTipo.add(c.nometipologia);
    });
    this.tipologie = Array.from(setTipo);
  }

  // Reset filtri e torna alla prima pagina
  resetFiltri(): void {
    this.filtroIdUtente = '';
    this.filtroIdCarta = '';
    this.filtroTipo = '';
    this.filtroScadenza = '';
    this.page = 1;
  }

  // Aggiorna paginazione al cambiare dei filtri
  onFiltersChange(): void {
    this.page = 1;
  }

  // 🔍 FILTRAGGIO COMPLETO FRONTEND
  get carteFiltrate(): CarteEmailDTO[] {

    const emailQ = this.filtroIdUtente.trim().toLowerCase();
    const idCartaQ = this.filtroIdCarta.trim();
    const tipoQ = this.filtroTipo.trim();
    const scadQ = this.filtroScadenza;

    return this.carte.filter(c => {

      const matchEmail = emailQ
        ? (c.emailUtente ?? '').toLowerCase().includes(emailQ)
        : true;

      const matchIdCarta = idCartaQ
        ? String(c.id) === idCartaQ
        : true;

      const matchTipo = tipoQ
        ? c.nometipologia === tipoQ
        : true;

      const matchScadenza = scadQ
        ? String(c.scadenza).startsWith(scadQ)
        : true;

      return matchEmail && matchIdCarta && matchTipo && matchScadenza;
    });
  }

  // 🧮 Numero totale pagine
  get totalPages(): number {
    return Math.max(1, Math.ceil(this.carteFiltrate.length / this.pageSize));
    //math.ceil calcola il numero di pagine
    //arrotondando per eccesso anche se impossibile avere < 1 pagina
  }

  get carteVisibili(): CarteEmailDTO[] {
    const start = (this.page - 1) * this.pageSize;
    return this.carteFiltrate.slice(start, start + this.pageSize);
  }

  prevPage(): void {
    if (this.page > 1) this.page--;
  }

  nextPage(): void {
    if (this.page < this.totalPages) this.page++;
  }

  onPageSizeChange(n: number | string): void {
    const v = Number(n);
    this.pageSize = Number.isFinite(v) && v > 0 ? v : 10;
    this.page = 1;
  }
}
