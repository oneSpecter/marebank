import { Component, OnInit } from '@angular/core';
import { CommonModule } from '@angular/common';
import { FormsModule } from '@angular/forms';
import { AdminAreaService } from '../../../services/admin-area/admin-area.service';
import { TransazioneUtenteDTO } from '../../../models/transazione-utente.dto';

@Component({
  selector: 'app-transazioni-admin',
  standalone: true,
  imports: [CommonModule, FormsModule],
  templateUrl: './transazioni-admin.component.html',
  styleUrls: ['./transazioni-admin.component.css']
})
export class TransazioniAdminComponent implements OnInit {

  transazioni: TransazioneUtenteDTO[] = [];

  query: string = '';      
  emailQuery: string = '';
  idQuery: string = '';
  importoQuery: string = '';
  fromDate: string = '';
  toDate: string = '';

  page = 1;
  pageSize = 10;

  constructor(private adminAreaService: AdminAreaService) {}

  ngOnInit(): void {
    this.caricaTutte();
  }

  caricaTutte(): void {
    this.adminAreaService.getAllTransazioni().subscribe({
      next: d => {
        this.transazioni = d ?? [];
        this.page = 1;
      },
      error: e => console.error('ERRORE CARICAMENTO TRANSAZIONI', e)
    });
  }

  onFiltersChange(): void {
    this.page = 1;
  }

  resetFiltroDate(): void {
    this.fromDate = '';
    this.toDate = '';
    this.onFiltersChange();
  }

  get transazioniFiltrate(): TransazioneUtenteDTO[] {
    const descQ = this.query.trim().toLowerCase();
    const emailQ = this.emailQuery.trim().toLowerCase();
    const idQ = this.idQuery.trim();
    const importoQ = this.importoQuery.trim().replace(",", ".");
    const importoNum = Number(importoQ);

    const from = this.fromDate ? new Date(this.fromDate) : null;
    const to = this.toDate ? new Date(this.toDate) : null;
    if (to) to.setHours(23, 59, 59, 999);

    return this.transazioni.filter(t => {

      const matchDesc = descQ
        ? (t.descrizione ?? "").toLowerCase().includes(descQ)
        : true;

      const matchEmail = emailQ
        ? (t.emailUtente ?? "").toLowerCase().includes(emailQ)
        : true;

      const matchId = idQ
        ? String(t.id) === idQ
        : true;

      const matchImporto = importoQ
        ? Number(t.importo) === importoNum
        : true;

      let matchDate = true;
      if (from || to) {
        const tDate = new Date(t.dataTransazione);
        const afterFrom = from ? tDate >= from : true;
        const beforeTo = to ? tDate <= to : true;
        matchDate = afterFrom && beforeTo;
      }

      return matchDesc && matchEmail && matchId && matchImporto && matchDate;
    });
  }

  get totalPages(): number {
    return Math.max(1, Math.ceil(this.transazioniFiltrate.length / this.pageSize));
  }

  get visibleTransazioni(): TransazioneUtenteDTO[] {
    const start = (this.page - 1) * this.pageSize;
    return this.transazioniFiltrate.slice(start, start + this.pageSize);
  }

  prevPage(): void {
    if (this.page > 1) this.page--;
  }

  nextPage(): void {
    if (this.page < this.totalPages) this.page++;
  }

  onChangePageSize(n: number | string): void {
    const v = Number(n);
    this.pageSize = Number.isFinite(v) && v > 0 ? v : 10;
    this.page = 1;
  }
}
