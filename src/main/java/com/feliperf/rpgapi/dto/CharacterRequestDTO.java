package com.feliperf.rpgapi.dto;

import jakarta.validation.constraints.*;
import lombok.*;

import java.util.Set;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class CharacterRequestDTO {

    @NotBlank(message = "Name is required")
    @Size(max = 100)
    private String name;

    @NotBlank(message = "Race is required")
    @Size(max = 50)
    private String race;

    @NotBlank(message = "Class is required")
    @Size(max = 50)
    private String characterClass;

    @NotNull(message = "Level is required")
    @Min(value = 1, message = "Min level is 1")
    @Max(value = 20, message = "Max level is 20")
    private Integer level;

    @NotNull(message = "Strength is required")
    @Min(value = 1)
    @Max(value = 20)
    private Integer strength;

    @NotNull(message = "Dexterity is required")
    @Min(value = 1)
    @Max(value = 20)
    private Integer dexterity;

    @NotNull(message = "Constitution is required")
    @Min(value = 1)
    @Max(value = 20)
    private Integer constitution;

    @NotNull(message = "Intelligence is required")
    @Min(value = 1)
    @Max(value = 20)
    private Integer intelligence;

    @NotNull(message = "Wisdom is required")
    @Min(value = 1)
    @Max(value = 20)
    private Integer wisdom;

    @NotNull(message = "Charisma is required")
    @Min(value = 1)
    @Max(value = 20)
    private Integer charisma;

    @Min(value = 1)
    private Integer hp;

    private Set<Long> spellIds;
}
