package com.mare_bank.backend.service;

import com.mare_bank.backend.dto.CreaTransazioneDTO;
import com.mare_bank.backend.dto.TransazioneDTO;
import com.mare_bank.backend.dto.TransazioniUtenteDTO;
import com.mare_bank.backend.entity.CartaPagamento;
import com.mare_bank.backend.entity.Transazione;
import com.mare_bank.backend.mapper.TransazioneMapper;
import com.mare_bank.backend.repository.CartaPagamentoRepository;
import com.mare_bank.backend.repository.TransazioneRepository;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

@Service
public class TransazioneService {

    private final TransazioneMapper transMapper;
    private final TransazioneRepository transRepo;
    private final CartaPagamentoRepository cartaRepo;

    public TransazioneService(TransazioneMapper transMapper, TransazioneRepository transRepo, CartaPagamentoRepository cartaRepo) {
        this.transMapper = transMapper;
        this.transRepo = transRepo;
        this.cartaRepo = cartaRepo;
    }

    //get services
    public List<TransazioniUtenteDTO> getAllTrans() {
        return transRepo.findAllDTO();
    }

    public TransazioneDTO getTransById(Long id){
        Transazione trans = transRepo.findById(id)
                .orElseThrow(() -> new RuntimeException("Transazione con id: " + id + " non trovata"));

        return transMapper.toDTO(trans);
    }

    public List<TransazioneDTO> getTransImportMaggioreof(BigDecimal req) {
        return transRepo.findByImportoMaggioreOf(req)
                .stream()
                .map(transMapper::toDTO)
                .toList();
    }

    public List<TransazioneDTO> getTransImportMinoreOf(BigDecimal req) {
        return transRepo.findByImportoMinoreOf(req)
                .stream()
                .map(transMapper::toDTO)
                .toList();
    }

    public List<TransazioneDTO> getTransFromCartaId(Long idCarta) {
        return transRepo.findByidCartaPagamento(idCarta)
                .stream()
                .map(transMapper::toDTO)
                .toList();
    }

    public List<TransazioneDTO> getMovimentiUtente(Long idUtente) {

        // prendo tutte le sue carte
        List<CartaPagamento> carte = cartaRepo.findByIdUtente(idUtente);

        // prendo tutte le transazioni delle carte
        List<Transazione> trans = new ArrayList<>();

        for (CartaPagamento carta : carte) {
            trans.addAll(transRepo.findByidCartaPagamento(carta.getId()));
        }

        // ordina per data
        trans.sort((a, b) -> b.getDataTransazione().compareTo(a.getDataTransazione()));

        // mappa a DTO
        return trans.stream()
                .map(transMapper::toDTO)
                .toList();
    }

    //post services
    public CreaTransazioneDTO creaTrans(CreaTransazioneDTO dto) {

        System.out.println(dto.getId());
        System.out.println(dto.getDescrizione());
        System.out.println(dto.getImporto());
        System.out.println(dto.getIdCarta());

        // 1. Recupero carta tramite ID passato dal dto
        CartaPagamento carta = cartaRepo.findById(dto.getIdCarta())
                .orElseThrow(() -> new RuntimeException("Carta non trovata con ID: " + dto.getIdCarta()));

        BigDecimal saldoAttuale = carta.getSaldo();

        // 2. Recupero soglia, percentuale e plafond
        Map<String, Object> info = cartaRepo.findCommissionDataByCartaId(carta.getId());

        BigDecimal soglia = (BigDecimal) info.get("soglia_commissione");
        BigDecimal perc = (BigDecimal) info.get("commissione_percentuale");
        BigDecimal plafond = (BigDecimal) info.get("plafond");

        BigDecimal importo = dto.getImporto();
        BigDecimal commissioneCalcolata = BigDecimal.ZERO;

        // 3. Commissione se uscita e supera soglia
        if (importo.compareTo(BigDecimal.ZERO) < 0 &&
                importo.abs().compareTo(soglia) > 0) {

            commissioneCalcolata = importo.abs()
                    .multiply(perc)
                    .divide(BigDecimal.valueOf(100));
        }

        // 4. Creo entity Transazione
        Transazione trans = new Transazione();
        trans.setImporto(importo);
        trans.setDescrizione(dto.getDescrizione());
        trans.setDataTransazione(LocalDateTime.now());
        trans.setCommissione(commissioneCalcolata);
        trans.setidCartaPagamento(carta.getId());

        // 5. Calcolo del nuovo saldo
        BigDecimal nuovoSaldo;

        if (importo.compareTo(BigDecimal.ZERO) < 0) { // uscita
            nuovoSaldo = saldoAttuale
                    .add(importo) // importo negativo → sottrai
                    .subtract(commissioneCalcolata);
        } else {
            nuovoSaldo = saldoAttuale.add(importo);
        }

        // 6. Controllo limite di scoperto
        if (importo.compareTo(BigDecimal.ZERO) < 0) {
            BigDecimal limiteNeg = plafond.negate();

            if (nuovoSaldo.compareTo(limiteNeg) < 0) {
                throw new RuntimeException("Transazione rifiutata: superato scoperto massimo (-plafond)");
            }
        }

        // 7. Aggiorno saldo carta
        carta.setSaldo(nuovoSaldo);
        cartaRepo.save(carta);

        // 8. Salvo transazione
        Transazione saved = transRepo.save(trans);

        // 9. Ritorno DTO aggiornato
        dto.setId(saved.getId());
        return dto;
    }

    /*public TransazioneDTO creaTrans(TransazioneDTO dto) {

        Transazione trans = transMapper.fromDTO(dto);

        BigDecimal importo = trans.getImporto();
        Long idCarta = trans.getidCartaPagamento();

        // 1. Recupero carta
        CartaPagamento carta = cartaRepo.findById(idCarta)
                .orElseThrow(() -> new RuntimeException("Carta non trovata"));

        BigDecimal saldoAttuale = carta.getSaldo();

        // 2. Recupero soglia, percentuale, plafond
        Map<String, Object> row = cartaRepo.findCommissionDataByCartaId(idCarta);

        BigDecimal soglia = (BigDecimal) row.get("soglia_commissione");
        BigDecimal perc = (BigDecimal) row.get("commissione_percentuale");
        BigDecimal plafond = (BigDecimal) row.get("plafond");

        // 3. Calcolo commissione
        BigDecimal commissioneCalcolata = BigDecimal.ZERO;

        if (importo.compareTo(BigDecimal.ZERO) < 0     // uscita
                && importo.abs().compareTo(soglia) > 0) {  // supera la soglia

            commissioneCalcolata = importo.abs()
                    .multiply(perc)
                    .divide(BigDecimal.valueOf(100));
        }

        trans.setCommissione(commissioneCalcolata);

        // 4. Calcolo nuovo saldo
        BigDecimal nuovoSaldo;

        if (importo.compareTo(BigDecimal.ZERO) < 0) { // uscita
            nuovoSaldo = saldoAttuale
                    .add(importo)                  // importo negativo -> sottrai
                    .subtract(commissioneCalcolata);
        } else { // entrata
            nuovoSaldo = saldoAttuale.add(importo);
        }

        // 5. saldo non può scendere sotto -plafond
        if (importo.compareTo(BigDecimal.ZERO) < 0) { // solo uscite

            BigDecimal limiteNegativo = plafond.negate();  // 500 -> -500

            if (nuovoSaldo.compareTo(limiteNegativo) < 0) {
                throw new RuntimeException("Transazione rifiutata: superato il limite massimo di scoperto (-plafond)");
            }
        }

        // 6. Aggiorno saldo carta
        carta.setSaldo(nuovoSaldo);
        cartaRepo.save(carta);

        // 7. Salvo transazione
        Transazione saved = transRepo.save(trans);

        return transMapper.toDTO(saved);
    }*/

    //put perche per logica una transazione non si puo modificare dopo averla effettuata

    //delete uguale a put
}
