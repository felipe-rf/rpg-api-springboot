package com.feliperf.rpgapi.dto;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class SpellSummaryDTO {

    private Long id;
    private String name;
    private Integer level;
    private String school;
}
