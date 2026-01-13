package com.mare_bank.backend.mapper;

import com.mare_bank.backend.dto.CartaPagamentoDTO;
import com.mare_bank.backend.entity.CartaPagamento;
import com.mare_bank.backend.repository.TipologiaCartaRepository;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Component;

@Component
public class CartePagamentoMapper {

    private final ModelMapper modelMapper;
    private final TipologiaCartaRepository tipologiaRepo;

    public CartePagamentoMapper(ModelMapper modelMapper, TipologiaCartaRepository tipologiaRepo) {
        this.modelMapper = modelMapper;
        this.tipologiaRepo = tipologiaRepo;
    }

    public CartaPagamentoDTO toDTO(CartaPagamento entity) {

        CartaPagamentoDTO dto = modelMapper.map(entity, CartaPagamentoDTO.class);

        // Prendo il nome della tipologia
        String nomeTipologia = tipologiaRepo.findById(entity.getidTipologiaCarta())
                .map(t -> t.getNome())
                .orElse("Sconosciuta");

        dto.setTipologia(nomeTipologia);

        return dto;
    }

    public CartaPagamento fromDTO(CartaPagamentoDTO dto) {
        return modelMapper.map(dto, CartaPagamento.class);
    }
}
