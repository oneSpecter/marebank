export interface CartaPagamento {
  id: number;
  numeroCarta: string;
  scadenza: string;
  saldo: number;
  idUtente: number;
  tipologia: string;
}
