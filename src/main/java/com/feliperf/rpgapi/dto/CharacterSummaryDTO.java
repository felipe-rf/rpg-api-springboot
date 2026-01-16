package com.feliperf.rpgapi.dto;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class CharacterSummaryDTO {

    private Long id;
    private String name;
    private String race;
    private String characterClass;
    private Integer level;
}
