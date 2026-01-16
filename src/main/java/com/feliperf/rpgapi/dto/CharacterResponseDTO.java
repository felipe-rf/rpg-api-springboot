package com.feliperf.rpgapi.dto;

import lombok.*;

import java.util.Set;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class CharacterResponseDTO {

    private Long id;
    private String name;
    private String race;
    private String characterClass;
    private Integer level;
    private Integer strength;
    private Integer dexterity;
    private Integer constitution;
    private Integer intelligence;
    private Integer wisdom;
    private Integer charisma;
    private Integer hp;
    private Set<SpellSummaryDTO> spells;
}
