package org.formation.coffeemachine2.mapper;

import org.formation.coffeemachine2.dto.CoffeeCreateDto;
import org.formation.coffeemachine2.dto.CoffeeDto;
import org.formation.coffeemachine2.entity.Coffee;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.ReportingPolicy;

@Mapper(componentModel = "spring", unmappedSourcePolicy = ReportingPolicy.ERROR)
public interface CoffeeMapper {
    CoffeeDto toDto(Coffee coffee);

    @Mapping(target = "id", ignore = true)
    Coffee toEntity(CoffeeCreateDto dto);
}
