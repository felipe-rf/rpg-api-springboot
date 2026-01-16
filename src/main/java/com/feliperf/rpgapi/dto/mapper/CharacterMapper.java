package com.feliperf.rpgapi.dto.mapper;

import com.feliperf.rpgapi.dto.CharacterRequestDTO;
import com.feliperf.rpgapi.dto.CharacterResponseDTO;
import com.feliperf.rpgapi.dto.CharacterSummaryDTO;
import com.feliperf.rpgapi.dto.SpellSummaryDTO;
import com.feliperf.rpgapi.model.Character;
import com.feliperf.rpgapi.model.Spell;
import org.springframework.stereotype.Component;

import java.util.Set;
import java.util.stream.Collectors;

@Component
public class CharacterMapper {

    public Character toEntity(CharacterRequestDTO dto) {
        return Character.builder()
                .name(dto.getName())
                .race(dto.getRace())
                .characterClass(dto.getCharacterClass())
                .level(dto.getLevel())
                .strength(dto.getStrength())
                .dexterity(dto.getDexterity())
                .constitution(dto.getConstitution())
                .intelligence(dto.getIntelligence())
                .wisdom(dto.getWisdom())
                .charisma(dto.getCharisma())
                .hp(dto.getHp())
                .build();
    }

    public CharacterResponseDTO toResponseDTO(Character character) {
        return CharacterResponseDTO.builder()
                .id(character.getId())
                .name(character.getName())
                .race(character.getRace())
                .characterClass(character.getCharacterClass())
                .level(character.getLevel())
                .strength(character.getStrength())
                .dexterity(character.getDexterity())
                .constitution(character.getConstitution())
                .intelligence(character.getIntelligence())
                .wisdom(character.getWisdom())
                .charisma(character.getCharisma())
                .hp(character.getHp())
                .spells(toSpellSummaryDTOs(character.getSpells()))
                .build();
    }

    public CharacterSummaryDTO toSummaryDTO(Character character) {
        return CharacterSummaryDTO.builder()
                .id(character.getId())
                .name(character.getName())
                .race(character.getRace())
                .characterClass(character.getCharacterClass())
                .level(character.getLevel())
                .build();
    }

    private Set<SpellSummaryDTO> toSpellSummaryDTOs(Set<Spell> spells) {
        return spells.stream()
                .map(spell -> SpellSummaryDTO.builder()
                        .id(spell.getId())
                        .name(spell.getName())
                        .level(spell.getLevel())
                        .school(spell.getSchool())
                        .build())
                .collect(Collectors.toSet());
    }
}
