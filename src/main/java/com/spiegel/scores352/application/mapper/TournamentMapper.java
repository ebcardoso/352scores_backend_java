package com.spiegel.scores352.application.mapper;

import org.mapstruct.BeanMapping;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;
import org.mapstruct.NullValuePropertyMappingStrategy;
import org.mapstruct.factory.Mappers;
import com.spiegel.scores352.application.dto.TournamentCreateDTO;
import com.spiegel.scores352.application.dto.TournamentDTO;
import com.spiegel.scores352.application.dto.TournamentUpdateDTO;
import com.spiegel.scores352.domain.model.Tournament;

@Mapper(componentModel = "spring")
public interface TournamentMapper {
    TournamentMapper INSTANCE = Mappers.getMapper(TournamentMapper.class);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "createdAt", ignore = true)
    @Mapping(target = "updatedAt", ignore = true)
    Tournament toEntity(TournamentCreateDTO dto);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "createdAt", ignore = true)
    @Mapping(target = "updatedAt", ignore = true)
    @BeanMapping(nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
    void toEntity(TournamentUpdateDTO dto, @MappingTarget Tournament model);

    TournamentDTO toDto(Tournament model);
}
