package com.feliperf.rpgapi.dto;

import lombok.*;

import java.util.List;
import java.util.Set;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class SpellResponseDTO {

    private Long id;
    private String name;
    private Integer level;
    private String school;
    private Integer range;
    private String components;
    private String duration;
    private String description;
    private Boolean concentration;
    private Boolean ritual;
    private List<String> classes;
    private Set<CharacterSummaryDTO> characters;
}
