package com.mare_bank.backend.service;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Map;
import java.util.Objects;

import com.mare_bank.backend.dto.CartaPagamentoDTO;
import com.mare_bank.backend.dto.UtenteCartaPagamentoDTO;
import com.mare_bank.backend.dto.UtenteDTO;
import com.mare_bank.backend.mapper.CartePagamentoMapper;
import com.mare_bank.backend.mapper.UtenteMapper;
import com.mare_bank.backend.repository.CartaPagamentoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.mare_bank.backend.entity.Utente;
import com.mare_bank.backend.repository.UtenteRepository;

@Service
public class UtenteService {

    private final UtenteMapper mapper;
    private final CartePagamentoMapper cMapper;
    private final UtenteRepository utenteRepo;
    private final CartaPagamentoRepository cartaRepo;

    public UtenteService(UtenteMapper mapper, CartePagamentoMapper cMapper, UtenteRepository utenteRepo, CartaPagamentoRepository cartaRepo) {
        this.mapper = mapper;
        this.cMapper = cMapper;
        this.utenteRepo = utenteRepo;
        this.cartaRepo = cartaRepo;
    }

    //get services
    public List<UtenteDTO> getAllUtente() {
        return utenteRepo.findAll()
                .stream()
                .map(mapper::toDTO)
                .toList();
    }

    public List<UtenteDTO> getAllAdmin() {
        return utenteRepo.allAdmin()
                .stream()
                .map(mapper::toDTO)
                .toList();
    }

    public int getCountCarte(long id) {
        return utenteRepo.countCarteUtente(id);
    }

    public UtenteDTO getUtenteById(Long id) {
        Utente utente = utenteRepo.findById(id)
                .orElseThrow(() -> new RuntimeException("Utente con " + id + " non trovato"));

        return mapper.toDTO(utente);
    }  

    public UtenteDTO getUtenteByEmail(String email) {
        Utente utente = utenteRepo.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("Utente: " + email + " non trovato"));

        return  mapper.toDTO(utente);
    }

    public UtenteCartaPagamentoDTO getUtenteCartePagamento(Long id) {
        Utente utente = utenteRepo.findById(id)
                .orElseThrow(() -> new RuntimeException("Utente con id " + id + " non trovato"));

        List<CartaPagamentoDTO> listaCarte = cartaRepo.findByIdUtente(id)
                .stream()
                .map(cMapper::toDTO)
                .toList();

        BigDecimal saldoTotale = listaCarte.stream()
                .map(CartaPagamentoDTO::getSaldo)
                .filter(Objects::nonNull)
                .reduce(BigDecimal.ZERO, BigDecimal::add); //somma da 0

        UtenteCartaPagamentoDTO dto = new UtenteCartaPagamentoDTO();
        dto.setId(utente.getId());
        dto.setNome(utente.getNome());
        dto.setCognome(utente.getCognome());
        dto.setEmail(utente.getEmail());
        dto.setSaldoTot(saldoTotale);
        dto.setCarte(listaCarte);

        return dto;
    }

    //post services non serve perche ho il register
    /*public UtenteDTO creaUtente(UtenteDTO dto) {
        Utente utente = mapper.fromDTO(dto);
        Utente salvato = utenteRepo.save(utente);

        return mapper.toDTO(salvato);
    }*/

    //put services
    public UtenteDTO updateUtente(Long id, UtenteDTO dto) {
        Utente utente = utenteRepo.findById(id)
                .orElseThrow(() -> new RuntimeException("Utente non trovato con id: " + id));

        utente.setNome(dto.getNome());
        utente.setCognome(dto.getCognome());
        utente.setEmail(dto.getEmail());
        utente.setDataNascita(dto.getDataNascita());

        Utente modificato = utenteRepo.save(utente);

        return mapper.toDTO(modificato);
    }

    //patch services
    public UtenteDTO partialUpdateUtente(Long id, Map<String, Object> updates) {
        Utente utente = utenteRepo.findById(id)
            .orElseThrow(() -> new RuntimeException("Utente non trovato con id: " + id));

        if (updates.containsKey("nome")) {
            utente.setNome((String) updates.get("nome"));
        }
        if (updates.containsKey("cognome")) {
            utente.setCognome((String) updates.get("cognome"));
        }
        if (updates.containsKey("email")) {
            utente.setEmail((String) updates.get("email"));
        }
        if (updates.containsKey("dataNascita")) {
            utente.setDataNascita(LocalDate.parse((String) updates.get("dataNascita")));
        }

        Utente modificato = utenteRepo.save(utente);

        return mapper.toDTO(modificato);
    }

    //delete services
    public void deleteUtente(Long id) {
        if (!utenteRepo.existsById(id)) {
            throw new RuntimeException("Utente non trovato");
        }

        utenteRepo.deleteById(id);
    }
}
