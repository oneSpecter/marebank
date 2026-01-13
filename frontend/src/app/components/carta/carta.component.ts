import { Component, OnInit, Input } from '@angular/core';
import { ActivatedRoute } from '@angular/router';
import { Chart } from 'chart.js/auto';
import { Router } from '@angular/router';
import { CommonModule, CurrencyPipe } from '@angular/common';
import { ModalBaseComponent } from '../shared/modal-base/modal-base.component';

import { CartaPagamento } from '../../models/carta-pagamento.model';
import { TipologiaCarta } from '../../models/tipologia-carta.model';
import { Transazione } from '../../models/transazione.model';
import { MainService } from '../../services/main/main.service';

@Component({
  selector: 'app-carta',
  standalone: true,
  imports: [CurrencyPipe, CommonModule, ModalBaseComponent],
  templateUrl: './carta.component.html',
  styleUrls: ['./carta.component.css']
})
export class CartaComponent implements OnInit {

  carta!: CartaPagamento;
  tipo!: TipologiaCarta;
  trans: Transazione[] = [];

  mostraTutte = false;
  ultime5: Transazione[] = [];

  entrate: number[] = [];
  uscite: number[] = [];

  chart: Chart | null = null;
  dialogVisibile = false;
  dialogTitolo = '';
  dialogMessaggio = '';
  dialogOnClose: (() => void) | null = null;

  constructor(
    private route: ActivatedRoute,
    private mainService: MainService,
    private router: Router
  ) { }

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

  ngOnInit(): void {
    const idCarta = Number(this.route.snapshot.params['id']);

    console.log(this.mainService.getCarteByUtente());

    this.mainService.getCartaById(idCarta).subscribe({
      next: cartaRes => {
        this.carta = cartaRes;

        // Tipo carta
        this.mainService.getTipologiaByNome(cartaRes.tipologia).subscribe({
          next: tipoRes => this.tipo = tipoRes
        });

        // Transazioni carta
        this.mainService.getTransazioniByCarta(cartaRes.id).subscribe({
          next: transazioni => {

            this.trans = transazioni;

            // Ordina dal più recente
            this.trans.sort((a, b) =>
              new Date(b.dataTransazione).getTime() - new Date(a.dataTransazione).getTime()
            );

            // Ultime 5
            this.ultime5 = this.trans.slice(0, 5);

            // Entrate / Uscite
            this.entrate = this.trans
              .filter(t => t.importo > 0)
              .map(t => t.importo);

            this.uscite = this.trans
              .filter(t => t.importo < 0)
              .map(t => Math.abs(t.importo));

            // Disegna grafico
            setTimeout(() => this.creaGrafico(), 100);
          }
        });
      }, error: err => {
        if (err) {
          this.apriDialog('Accesso negato', 'Non puoi accedere a questa carta.', () => {
            this.router.navigate(['/home']);
          });
        }
      }
    });
  }

  //grafico matto
  creaGrafico() {
    const canvas = document.getElementById('grafico') as HTMLCanvasElement;
    if (!canvas) return;

    // Distruggi grafico precedente
    this.chart?.destroy();

    // Somma entrate / uscite
    const totalEntrate = this.entrate.reduce((a, b) => a + b, 0);
    const totalUscite = this.uscite.reduce((a, b) => a + b, 0);

    this.chart = new Chart(canvas, {
      type: 'bar',
      data: {
        labels: ['Entrate', 'Uscite'],
        datasets: [
          {
            label: 'Entrate (€)',
            data: [totalEntrate, 0],
            backgroundColor: '#2ecc71',
            borderRadius: 8,
            barThickness: 60
          },
          {
            label: 'Uscite (€)',
            data: [0, totalUscite],
            backgroundColor: '#e74c3c',
            borderRadius: 8,
            barThickness: 60
          }
        ]
      },
      options: {
        responsive: true,
        plugins: {
          legend: {
            position: 'top',
            labels: {
              padding: 20,
              font: { size: 14 }
            }
          }
        },
        scales: {
          y: {
            beginAtZero: true,
            grace: '20%',
            ticks: {
              font: { size: 14 }
            }
          },
          x: {
            ticks: {
              font: { size: 14 }
            }
          }
        },
        layout: {
          padding: { top: 30, bottom: 10 }
        }
      }
    });
  }
}
