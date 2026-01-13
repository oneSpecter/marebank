package com.mare_bank.backend.service;

import com.mare_bank.backend.dto.TipologiaCartaDTO;
import com.mare_bank.backend.entity.TipologiaCarta;
import com.mare_bank.backend.mapper.TipologiaCartaMapper;
import com.mare_bank.backend.repository.TipologiaCartaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Service
public class TipologiaCartaService {

    private final TipologiaCartaMapper mapper;
    private final TipologiaCartaRepository tipoRepo;

    public TipologiaCartaService(TipologiaCartaMapper mapper, TipologiaCartaRepository tipoRepo) {
        this.mapper = mapper;
        this.tipoRepo = tipoRepo;
    }

    //get services
    public List<TipologiaCartaDTO> getAllTipologie() {
        return tipoRepo.findAll()
                .stream()
                .map(mapper::toDTO)
                .toList();
    }

    public TipologiaCartaDTO getTipologiaById(Long id) {
        TipologiaCarta tipologia = tipoRepo.findById(id)
                .orElseThrow(() -> new RuntimeException("Tipologia carta con " + id + " non trovata"));

        return mapper.toDTO(tipologia);
    }

    public TipologiaCartaDTO getTipologiaByNome(String nome) {
        TipologiaCarta tipologia = tipoRepo.findByNome(nome)
                .orElseThrow(() -> new RuntimeException("Tipologia carta con nome:  " + nome + " non trovata"));

        return mapper.toDTO(tipologia);
    }

    //post service
    public TipologiaCartaDTO creaTipologiaCarta(TipologiaCartaDTO dto) {
        TipologiaCarta carta = mapper.fromDTO(dto);
        TipologiaCarta salvata = tipoRepo.save(carta);

        return mapper.toDTO(salvata);
    }

    //put services
    public TipologiaCartaDTO updateTipologiaCarta(Long id, TipologiaCartaDTO dto) {
        TipologiaCarta tipologia = tipoRepo.findById(id)
                .orElseThrow(() -> new RuntimeException("Carta con id: " + id + " non trovata"));

        tipologia.setNome(dto.getNome());
        tipologia.setCommissionePercentuale(dto.getCommissionePercentuale());
        tipologia.setSogliaCommissione(dto.getSogliaCommissione());
        tipologia.setDataInizio(dto.getDataInizio());
        tipologia.setDataFine(dto.getDataFine());
        tipologia.setPlafond(dto.getPlafond());
        tipologia.setDescrizione(dto.getDescrizione());

        TipologiaCarta modificata = tipoRepo.save(tipologia);

        return mapper.toDTO(modificata);
    }

    //delete services
    public void deleteTipologiaCarta(Long id) {
        if (!tipoRepo.existsById(id)) {
            throw new RuntimeException("TipologiaCarta non trovata");
        }

        tipoRepo.deleteById(id);
    }
}

