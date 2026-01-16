package com.feliperf.rpgapi.dto;

import jakarta.validation.constraints.*;
import lombok.*;

import java.util.List;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class SpellRequestDTO {

    @NotBlank(message = "Name is required")
    @Size(max = 100)
    private String name;

    @NotNull(message = "Level is required")
    @Min(value = 0, message = "Min level is 0")
    @Max(value = 9, message = "Max level is 9")
    private Integer level;

    @NotBlank(message = "School is required")
    private String school;

    private Integer range;

    private String components;

    @NotBlank(message = "Duration is required")
    private String duration;

    @NotBlank(message = "Description is required")
    private String description;

    private Boolean concentration;

    private Boolean ritual;

    private List<String> classes;
}
