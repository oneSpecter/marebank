// transazione.model.ts
export interface TransazioneUtenteDTO {
  id: number;
  importo: number;
  commissione: number;
  descrizione: string | "Movimento generico";
  dataTransazione: string;
  emailUtente: string;
  idCarta: number;
}
