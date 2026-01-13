package com.mare_bank.backend.mapper;

import com.mare_bank.backend.dto.TransazioneDTO;
import com.mare_bank.backend.entity.Transazione;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class TransazioneMapper {

    private final ModelMapper modelMapper;

    public TransazioneMapper(ModelMapper modelMapper) {
        this.modelMapper = modelMapper;
    }

    public TransazioneDTO toDTO(Transazione transazione) {
        return modelMapper.map(transazione, TransazioneDTO.class);
    }

    public Transazione fromDTO(TransazioneDTO dto) {
        return modelMapper.map(dto, Transazione.class);
    }
}
