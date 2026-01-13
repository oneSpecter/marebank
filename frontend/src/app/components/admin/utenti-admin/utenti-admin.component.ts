import { Component, OnInit } from '@angular/core';
import { CommonModule } from '@angular/common';
import { FormsModule } from '@angular/forms';
import { AdminAreaService } from '../../../services/admin-area/admin-area.service';
import { Utente } from '../../../models/Utente.model';
import { ModalBaseComponent } from '../../shared/modal-base/modal-base.component';

@Component({
  selector: 'app-utenti-admin',
  standalone: true,
  imports: [CommonModule, FormsModule, ModalBaseComponent],
  templateUrl: './utenti-admin.component.html',
  styleUrls: ['./utenti-admin.component.css']
})
export class UtentiAdminComponent implements OnInit {
  // dati
  utenti: Utente[] = [];
  utentiFiltrati: Utente[] = [];

  // filtro testo
  filtro = '';

  // stato modale
  showModal = false;
  saving = false;
  utenteSelezionato: Utente | null = null;

  // campi form (template-driven)
  email = '';
  nome = '';
  cognome = '';
  dataNascita = ''; // "YYYY-MM-DD"

  // paginazione
  page = 1;
  pageSize = 10;
  dialogVisibile = false;
  dialogTitolo = '';
  dialogMessaggio = '';
  dialogOnClose: (() => void) | null = null;
  confermaEliminazioneVisibile = false;
  utenteDaEliminare: Utente | null = null;

  constructor(private adminAreaService: AdminAreaService) { }

  ngOnInit(): void {
    this.adminAreaService.getAllUsers().subscribe({
      next: (data) => {
        this.utenti = data ?? [];
        this.utentiFiltrati = data ?? [];
        this.page = 1;
      },
      error: (err) => console.error('ERRORE CARICAMENTO UTENTI', err)
    });
  }

  // filtro client-side
  filtra() {
    const f = this.filtro.toLowerCase().trim();
    this.utentiFiltrati = this.utenti.filter(u =>
      (u.nome ?? '').toLowerCase().includes(f) ||
      (u.cognome ?? '').toLowerCase().includes(f) ||
      (u.email ?? '').toLowerCase().includes(f)
    );
    this.page = 1; // torna alla prima pagina
  }

  // paginazione
  get totalPages(): number {
    return Math.max(1, Math.ceil(this.utentiFiltrati.length / this.pageSize));
  }

  get visibleUtenti(): Utente[] {
    const start = (this.page - 1) * this.pageSize;
    return this.utentiFiltrati.slice(start, start + this.pageSize);
  }

  prevPage(): void { if (this.page > 1) this.page--; }
  nextPage(): void { if (this.page < this.totalPages) this.page++; }

  onChangePageSize(n: number | string): void {
    const v = Number(n);
    this.pageSize = Number.isFinite(v) && v > 0 ? v : 10;
    this.page = 1;
  }

  // modale
  apriModale(u: Utente) {
    this.utenteSelezionato = { ...u };
    this.email = u.email ?? '';
    this.nome = u.nome ?? '';
    this.cognome = u.cognome ?? '';
    this.dataNascita = u.dataNascita ?? '';
    this.showModal = true;
    document.body.style.overflow = 'hidden';
  }

  chiudiModale() {
    this.showModal = false;
    this.utenteSelezionato = null;
    document.body.style.overflow = '';
  }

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

  salva() {
    if (!this.utenteSelezionato) return;
    this.saving = true;

    const id = this.utenteSelezionato.id;
    const payload: Utente = {
      ...this.utenteSelezionato,
      email: this.email,
      nome: this.nome,
      cognome: this.cognome,
      dataNascita: this.dataNascita || null
    } as Utente;

    this.adminAreaService.postModificaUtente(id, payload).subscribe({
      next: (updated) => {
        this.utenti = this.utenti.map(u => (u.id === id ? { ...u, ...updated } as Utente : u));
        this.filtra(); // rigenera lista filtrata + reset pagina a 1
        this.saving = false;
        this.chiudiModale();
      },
      error: () => {
        this.saving = false;
        this.apriDialog('Errore', 'Errore durante il salvataggio delle modifiche.');
        this.chiudiModale();
      }
    });
  }

  apriConfermaEliminazione(u: Utente) {
    this.utenteDaEliminare = u;
    this.confermaEliminazioneVisibile = true;
  }

  confermaEliminaUtente() {
    if (!this.utenteDaEliminare) return;

    const id = this.utenteDaEliminare.id;
    this.adminAreaService.eliminaUtente(id).subscribe({
      next: () => {
        this.utenti = this.utenti.filter(x => x.id !== id);
        this.filtra();
        if (this.page > this.totalPages) this.page = this.totalPages;
        this.apriDialog('Utente eliminato', 'Utente eliminato con successo.');
        this.confermaEliminazioneVisibile = false;
        this.utenteDaEliminare = null;
      },
      error: (err) => {
        console.error(err);
        this.apriDialog('Errore', "Errore durante l'eliminazione dell'utente.");
        this.confermaEliminazioneVisibile = false;
        this.utenteDaEliminare = null;
      }
    });
  }
}
