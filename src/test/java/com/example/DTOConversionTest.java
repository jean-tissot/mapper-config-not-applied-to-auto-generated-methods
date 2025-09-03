package com.example;

import com.example.dto.HouseDTO;
import com.example.dto.PersonDTO;
import com.example.mapper.DTOMapper;
import org.junit.jupiter.api.Test;
import org.mapstruct.factory.Mappers;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

public class DTOConversionTest {

    private final DTOMapper dtoMapper = Mappers.getMapper(DTOMapper.class);

    @Test
    void houseConversionIgnoringIds() {
        var houseDTO = new HouseDTO(1L, "adress", new PersonDTO(2L, "john"));
        var house = dtoMapper.fromDTO(houseDTO);
        assertThat(house.id()).isNull();

        // The id of the person should be null but is not
        assertThat(house.owner().id()).isNull();
    }

    @Test
    void personListConversionIgnoringIds() {
        var personsDto = List.of(new PersonDTO(2L, "john"));
        var persons = dtoMapper.fromListDTO(personsDto);

        // The id of the person should be null but is not
        assertThat(persons.getFirst().id()).isNull();
    }
}
