import { Component, OnInit } from '@angular/core';
import { AdminAreaService } from '../../../services/admin-area/admin-area.service';
import { TipologiaCarta } from '../../../models/tipologia-carta.model';
import { CommonModule } from '@angular/common';
import { FormsModule } from '@angular/forms';
import { ModalBaseComponent } from '../../shared/modal-base/modal-base.component';

@Component({
  selector: 'app-tipologie-admin',
  standalone: true,
  imports: [CommonModule, FormsModule, ModalBaseComponent],
  templateUrl: './tipologie-admin.component.html',
  styleUrls: ['./tipologie-admin.component.css']
})
export class TipologieAdminComponent implements OnInit {

  tipo: TipologiaCarta[] = [];

  page = 1;
  pageSize = 10;

  modalOpen = false;
  editing = false;
  editingId: number | null = null;

  form: TipologiaCarta = {
    nome: '',
    descrizione: '',
    plafond: 0,
    sogliaCommissione: 0,
    commissionePercentuale: 0,
    dataInizio: '',
    dataFine: null
  };

  constructor(private adminAreaService: AdminAreaService) {}

  ngOnInit(): void {
    this.caricaTipologie();
  }

  caricaTipologie() {
    this.adminAreaService.getAllTipologie().subscribe({
      next: data => {
        this.tipo = data;
        this.page = 1;
      },
      error: err => console.error("ERRORE CARICAMENTO TIPOLOGIE", err)
    });
  }


  get totalPages(): number {
    return Math.max(1, Math.ceil(this.tipo.length / this.pageSize));
  }

  get tipologieVisibili(): TipologiaCarta[] {
    const start = (this.page - 1) * this.pageSize;
    return this.tipo.slice(start, start + this.pageSize);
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

  openCreate() {
    this.modalOpen = true;
    this.editing = false;
    this.editingId = null;

    this.form = {
      nome: '',
      descrizione: '',
      plafond: 0,
      sogliaCommissione: 0,
      commissionePercentuale: 0,
      dataInizio: '',
      dataFine: null
    };
  }

  openEdit(t: TipologiaCarta) {
    this.modalOpen = true;
    this.editing = true;
    this.editingId = t.id!;
    this.form = { ...t };
  }

  closeModal() {
    this.modalOpen = false;
  }

  submitForm() {
    if (this.editing) {
      this.modificaTipologia(this.editingId!, this.form);
    } else {
      this.creaTipologia(this.form);
    }
    this.closeModal();
  }

  creaTipologia(tipologia: TipologiaCarta) {
    this.adminAreaService.postCreateTipologia(tipologia).subscribe({
      next: () => this.caricaTipologie(),
      error: err => console.error("ERRORE CREAZIONE", err)
    });
  }

  modificaTipologia(id: number, tipologia: TipologiaCarta) {
    this.adminAreaService.postModificaTipologia(id, tipologia).subscribe({
      next: () => this.caricaTipologie(),
      error: err => console.error("ERRORE MODIFICA", err)
    });
  }
}
