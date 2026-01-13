import { Component, OnInit } from '@angular/core';
import { CommonModule, CurrencyPipe } from '@angular/common';
import { ChartData, ChartOptions } from 'chart.js';
import { ChartModule } from 'primeng/chart';
import { MainService } from '../../services/main/main.service';
import { Transazione } from '../../models/transazione.model';

@Component({
  selector: 'app-movimenti',
  standalone: true,
  imports: [CurrencyPipe, CommonModule, ChartModule],
  templateUrl: './movimenti.component.html',
  styleUrls: ['./movimenti.component.css']
})

export class MovimentiComponent implements OnInit {

  constructor(
    private mainService: MainService
  ) { }

  movimenti: Transazione[] = [];
  graficoData: ChartData<'doughnut'> = { labels: [], datasets: [] };
  graficoOptions: ChartOptions<'doughnut'> = {};

  totaleEntrate = 0;
  totaleUscite = 0;

  ngOnInit(): void {
    this.mainService.getMovimentiUtente().subscribe({
      next: movs => {
        // Ordina movimenti dalla data più recente alla meno recente
        this.movimenti = [...movs].sort((a, b) =>
          new Date(b.dataTransazione).getTime() - new Date(a.dataTransazione).getTime()
        );
        console.log("Movimenti caricati:", movs);

        // Calcola totali
        this.totaleEntrate = movs
          .filter(m => m.importo > 0)
          .reduce((sum, m) => sum + m.importo, 0);

        this.totaleUscite = movs
          .filter(m => m.importo < 0)
          .reduce((sum, m) => sum + (Math.abs(m.importo) + m.commissione), 0);

        this.preparaGrafico();
      },
      error: err => console.error("Errore movimenti:", err)
    });
  }

  preparaGrafico() {
    this.graficoData = {
      labels: ['Entrate', 'Uscite'],
      datasets: [
        {
          data: [this.totaleEntrate, this.totaleUscite],
          backgroundColor: ['#2ecc71', '#e74c3c'],
          hoverOffset: 8,
          borderWidth: 0
        }
      ]
    };

    this.graficoOptions = {
      cutout: '60%',
      maintainAspectRatio: false,
      plugins: {
        legend: {
          position: 'bottom',
          labels: {
            usePointStyle: true,
            padding: 16
          }
        }
      }
    };
  }
}
