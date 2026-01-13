package com.mare_bank.backend.service;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

import com.mare_bank.backend.dto.CartaPagamentoDTO;
import com.mare_bank.backend.dto.CarteEmailDTO;
import com.mare_bank.backend.dto.CreaCartaDTO;
import com.mare_bank.backend.dto.TransazioniUtenteDTO;
import com.mare_bank.backend.entity.TipologiaCarta;
import com.mare_bank.backend.entity.Utente;
import com.mare_bank.backend.mapper.CartePagamentoMapper;
import com.mare_bank.backend.repository.TipologiaCartaRepository;
import com.mare_bank.backend.repository.UtenteRepository;
import org.springframework.stereotype.Service;

import com.mare_bank.backend.repository.CartaPagamentoRepository;
import com.mare_bank.backend.entity.CartaPagamento;

@Service // Contiene la logica di business delle carte
public class CartaPagamentoService {

    private final CartaPagamentoRepository cartaRepo;
    private final TipologiaCartaRepository tipologiaRepo;
    private final UtenteRepository utenteRepo;
    private final CartePagamentoMapper mapper;

    public CartaPagamentoService(
            CartaPagamentoRepository cartaRepo,
            TipologiaCartaRepository tipologiaRepo,
            UtenteRepository utenteRepo,
            CartePagamentoMapper mapper
    ) {
        this.cartaRepo = cartaRepo;
        this.tipologiaRepo = tipologiaRepo;
        this.utenteRepo = utenteRepo;
        this.mapper = mapper;
    }

    // ------- GET services -------

    // Ritorna tutte le carte esistenti
    public List<CarteEmailDTO> getAllcarte() {
        return cartaRepo.findAllCarteEmail();
    }

    // Ritorna una carta per ID, altrimenti errore
    public CartaPagamentoDTO getCartaById(Long id) {
        CartaPagamento carta = cartaRepo.findById(id)
                .orElseThrow(() -> new RuntimeException("Carta con " + id + " non trovata")); //optional
        return mapper.toDTO(carta);
    }

    // Ritorna una carta tramite numero carta
    public CartaPagamentoDTO getCartaByNumeroCarta(String numeroCarta) {
        CartaPagamento carta = cartaRepo.findByNumeroCarta(numeroCarta)
                .orElseThrow(() -> new RuntimeException("Carta numero: " + numeroCarta + " non trovata"));
        return mapper.toDTO(carta);
    }

    // Ritorna tutte le carte di un utente
    public List<CartaPagamentoDTO> getCartaByUtenteId(Long idUtente){
        return cartaRepo.findByIdUtente(idUtente)
                .stream()
                .map(mapper::toDTO)
                .toList();
    }

    // Ritorna carte filtrate per tipologia carta
    public List<CartaPagamentoDTO> getCartaByTipologiaCartaId(Long idTipologiaCarta){
        return cartaRepo.findByIdTipologiaCarta(idTipologiaCarta)
                .stream()
                .map(mapper::toDTO)
                .toList();
    }

    // Ritorna carte filtrate per tipologia e utente
    public List<CartaPagamentoDTO> getCartaByTipologiaByUtente(Long idTipologiaCarta, Long idUtente){
        return cartaRepo.findByIdTipologiaCartaAndIdUtente(idTipologiaCarta, idUtente)
                .stream()
                .map(mapper::toDTO)
                .toList();
    }

    // ------- POST service -------

    // Crea una nuova carta a partire da un DTO
    /*public CartaPagamentoDTO creaCartaPagamento(CartaPagamentoDTO dto) {
        CartaPagamento carta = mapper.fromDTO(dto); // DTO → Entity
        CartaPagamento salvata = cartaRepo.save(carta); // Salvataggio DB
        return mapper.toDTO(salvata); // Entity → DTO
    }*/

    public CartaPagamentoDTO creaCarta(CreaCartaDTO dto, String emailUtente) {

        int limit = 4;

        // 1) Recupera utente autenticato
        Utente utente = utenteRepo.findByEmail(emailUtente)
                .orElseThrow(() -> new RuntimeException("Utente non trovato"));

        int numeroCarte = cartaRepo.countCarteUtente(utente.getId());
        if (numeroCarte >= limit) {
            throw new RuntimeException("Limite massimo di 4 carte raggiunto");
        }

        // 2) Recupera tipologia
        TipologiaCarta tipo = tipologiaRepo.findByNome(dto.getTipologia())
                .orElseThrow(() -> new RuntimeException("Tipologia non trovata"));

        Long lastId = cartaRepo.trovaLastCardId();

        if (lastId == null) {
            lastId = 0L;
        }

        // 3) Crea nuova carta
        CartaPagamento carta = new CartaPagamento();
        carta.setNumeroCarta(generaNumeroCarta(lastId, tipo.getId()));
        carta.setScadenza(LocalDate.now().plusYears(3)); // 3 anni
        carta.setSaldo(BigDecimal.ZERO);
        carta.setUtente(utente.getId());
        carta.setidTipologiaCarta(tipo.getId());

        // 4) Salva nel DB
        CartaPagamento salvata = cartaRepo.save(carta);

        // 5) Ritorna DTO
        return mapper.toDTO(salvata);
    }

    private static String generaNumeroCarta(long lastId, long tipoId) {
        StringBuilder sb = new StringBuilder();

        sb.append("4");//identificativo circuito
        sb.append(10+tipoId);//int di due cifre che identifica la tipologia di carta
        //se cambia shalla perche tanto aumento solo l'id delle tipologie non le cancello
        sb.append("842"); //Bin di qui primo numero identifica circuito

        int cifreId = 16 - sb.length() - 1; //calcola le cifre che posso usare per l'id, -1 è per il check int luhn
        String idFormattato = String.format("%0" + cifreId + "d", lastId+1); //000...id++
        sb.append(idFormattato); // account number

        //per il check
        int checkDigit = luhnFormula(sb.toString());
        sb.append(checkDigit); //check int

        return sb.toString();
    }

    private static int luhnFormula(String number) {
        int sum = 0;
        boolean alternate = true; // true perché la prossima cifra (quella finale) sarebbe raddoppiata

        for (int i = number.length() - 1; i >= 0; i--) {
            int n = number.charAt(i) - '0'; //converto caratteri in cifra

            if (alternate) { //cifra viene raddoppiata
                n *= 2;
                if (n > 9) n = (n % 10) + 1;
            }

            sum += n;
            alternate = !alternate; //raddoppio/non raddoppio/raddoppio/...per ogni cifra
        }

        //tocca trovare la cifra che rende la somma % 10 = 0
        return (10 - (sum % 10)) % 10; //calcolo cifra e controllo se non è 0 senno 10 % (multiplo di 10) { res = 0}
    }

    // ------- PUT service -------

    // Aggiorna solo il saldo della carta
    public CartaPagamentoDTO updateCartaPagamento(Long id, CartaPagamentoDTO dto) {
        CartaPagamento carta = cartaRepo.findById(id)
                .orElseThrow(() -> new RuntimeException("Carta con id: " + id + " non trovata"));

        carta.setSaldo(dto.getSaldo()); // Aggiorna il saldo

        CartaPagamento modificata = cartaRepo.save(carta);
        return mapper.toDTO(modificata);
    }

    // ------- DELETE service -------

    // Elimina una carta tramite ID
    public void deleteCartaPagamento(Long id) {
        if (!cartaRepo.existsById(id)) { // Controlla se esiste
            throw new RuntimeException("CartaPagamento non trovata");
        }
        cartaRepo.deleteById(id); // Elimina dal DB
    }
}