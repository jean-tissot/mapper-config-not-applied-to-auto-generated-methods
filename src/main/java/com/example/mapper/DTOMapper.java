package com.example.mapper;

import com.example.domain.House;
import com.example.domain.Person;
import com.example.dto.HouseDTO;
import com.example.dto.PersonDTO;
import org.mapstruct.Mapper;

import java.util.List;

@Mapper(config = IgnoreIdMapperConfig.class)
public interface DTOMapper {

    House fromDTO(HouseDTO house);

    List<Person> fromListDTO(List<PersonDTO> houses);
}
