export interface TipologiaCarta {
  id?: number;
  nome: string;
  commissionePercentuale: number;
  sogliaCommissione: number;
  dataInizio: string;
  dataFine: string | null;
  plafond: number;
  descrizione: string;
}
