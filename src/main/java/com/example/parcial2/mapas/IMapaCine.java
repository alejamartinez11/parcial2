package com.example.parcial2.mapas;

import com.example.parcial2.modelos.Cine;
import com.example.parcial2.modelos.dtos.CineDTO;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import java.util.List;

@Mapper(componentModel = "spring")
public interface IMapaCine {

    CineDTO convertirModeloADto(Cine cine);

    Cine convertirDtoAModelo(CineDTO cineDTO);

    List<CineDTO> convertirListaADto(List<Cine> lista);

    List<Cine> convertirListaAModelo(List<CineDTO> lista);
}