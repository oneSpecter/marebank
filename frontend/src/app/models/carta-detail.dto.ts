import { TipologiaCarta } from "./tipologia-carta.model";
import { Transazione } from "./transazione.model";
import { CartaPagamento } from "./carta-pagamento.model";

export interface CartaDetailDTO {
  carta: CartaPagamento;
  tipologia: TipologiaCarta;
  transazioni: Transazione[];
}
