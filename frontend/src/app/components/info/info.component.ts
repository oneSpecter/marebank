import { Component, OnInit } from '@angular/core';
import { MainService } from '../../services/main/main.service';
import { TipologiaCarta } from '../../models/tipologia-carta.model';
import { CommonModule } from '@angular/common';

@Component({
  selector: 'app-info',
  imports: [CommonModule],
  templateUrl: './info.component.html',
  styleUrl: './info.component.css'
})
export class InfoComponent implements OnInit{

  constructor(private mainService: MainService) {}

  tipologie: TipologiaCarta[] = [];

  tipologiaSelezionata: string = "";

  ngOnInit(): void {
    this.mainService.getTipologieCarte().subscribe({
      next: (res: TipologiaCarta[]) => {
        console.log("TIPOLOGIE ARRIVATE:", res);
        this.tipologie = res;
      },
      error: err => console.error("Errore richiesta tipologie:", err)
    });
  }
}
