export interface Transazione {
  id: number;
  importo: number;
  commissione: number;
  dataTransazione: string;
  descrizione: string | null;
  idCartaPagamento: number;
}
