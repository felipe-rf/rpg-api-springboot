package com.feliperf.rpgapi.dto.mapper;

import com.feliperf.rpgapi.dto.CharacterSummaryDTO;
import com.feliperf.rpgapi.dto.SpellRequestDTO;
import com.feliperf.rpgapi.dto.SpellResponseDTO;
import com.feliperf.rpgapi.dto.SpellSummaryDTO;
import com.feliperf.rpgapi.model.Character;
import com.feliperf.rpgapi.model.Spell;
import org.springframework.stereotype.Component;

import java.util.Set;
import java.util.stream.Collectors;

@Component
public class SpellMapper {

    public Spell toEntity(SpellRequestDTO dto) {
        return Spell.builder()
                .name(dto.getName())
                .level(dto.getLevel())
                .school(dto.getSchool())
                .range(dto.getRange())
                .components(dto.getComponents())
                .duration(dto.getDuration())
                .description(dto.getDescription())
                .concentration(dto.getConcentration() != null ? dto.getConcentration() : false)
                .ritual(dto.getRitual() != null ? dto.getRitual() : false)
                .classes(dto.getClasses())
                .build();
    }

    public SpellResponseDTO toResponseDTO(Spell spell) {
        return SpellResponseDTO.builder()
                .id(spell.getId())
                .name(spell.getName())
                .level(spell.getLevel())
                .school(spell.getSchool())
                .range(spell.getRange())
                .components(spell.getComponents())
                .duration(spell.getDuration())
                .description(spell.getDescription())
                .concentration(spell.getConcentration())
                .ritual(spell.getRitual())
                .classes(spell.getClasses())
                .characters(toCharacterSummaryDTOs(spell.getCharacters()))
                .build();
    }

    public SpellSummaryDTO toSummaryDTO(Spell spell) {
        return SpellSummaryDTO.builder()
                .id(spell.getId())
                .name(spell.getName())
                .level(spell.getLevel())
                .school(spell.getSchool())
                .build();
    }

    private Set<CharacterSummaryDTO> toCharacterSummaryDTOs(Set<Character> characters) {
        return characters.stream()
                .map(character -> CharacterSummaryDTO.builder()
                        .id(character.getId())
                        .name(character.getName())
                        .race(character.getRace())
                        .characterClass(character.getCharacterClass())
                        .level(character.getLevel())
                        .build())
                .collect(Collectors.toSet());
    }
}
