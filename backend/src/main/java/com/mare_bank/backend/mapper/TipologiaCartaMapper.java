package com.mare_bank.backend.mapper;

import com.mare_bank.backend.dto.TipologiaCartaDTO;
import com.mare_bank.backend.entity.TipologiaCarta;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Component;

@Component
public class TipologiaCartaMapper {

    private final ModelMapper modelMapper;

    public TipologiaCartaMapper(ModelMapper modelMapper) {
        this.modelMapper = modelMapper;
    }

    public TipologiaCartaDTO toDTO(TipologiaCarta tipologiaCarta) {
        return modelMapper.map(tipologiaCarta, TipologiaCartaDTO.class);
    }

    public TipologiaCarta fromDTO(TipologiaCartaDTO dto) {
        return modelMapper.map(dto, TipologiaCarta.class);
    }
}
