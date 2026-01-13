package com.mare_bank.backend.mapper;

import com.mare_bank.backend.dto.UtenteDTO;
import com.mare_bank.backend.entity.Utente;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

/*@Component
public class UtenteMapper {

    public UtenteDTO toDTO(Utente utente){
        UtenteDTO dto = new UtenteDTO();
        dto.setId(utente.getId());
        dto.setNome(utente.getNome());
        dto.setCognome(utente.getCognome());
        dto.setEmail(utente.getEmail());
        dto.setDataNascita(utente.getDataNascita());
        return dto;
    }

    public Utente fromDTO(UtenteDTO dto){
        Utente utente = new Utente();
        utente.setId(dto.getId());
        utente.setNome(dto.getNome());
        utente.setCognome(dto.getCognome());
        utente.setEmail(dto.getEmail());
        utente.setDataNascita(dto.getDataNascita());
        return utente;
    }
}*/

@Component
public class UtenteMapper {

    private final ModelMapper modelMapper;

    public UtenteMapper(ModelMapper modelMapper) {
        this.modelMapper = modelMapper;
    }

    public UtenteDTO toDTO(Utente utente) {
        return modelMapper.map(utente, UtenteDTO.class);
    }

    public Utente fromDTO(UtenteDTO dto) {
        return modelMapper.map(dto, Utente.class);
    }
}

