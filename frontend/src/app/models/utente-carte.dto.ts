import { CartaPagamento } from "./carta-pagamento.model";

export interface UtenteCarteDTO {
  id: number;
  nome: string;
  cognome: string;
  email: string;
  saldoTot: number;
  carte: CartaPagamento[];
}
