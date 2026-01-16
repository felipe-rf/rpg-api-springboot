package com.feliperf.rpgapi.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.*;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

@Entity
@Table(name = "spells")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Spell {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "Name is required")
    @Size(max = 100)
    @Column(nullable = false, length = 100)
    private String name;

    @Min(value = 1, message = "Min level is 1")
    @Max(value = 20, message = "Max level is 20")
    @Column(nullable = false)
    private Integer level;

    @NotBlank(message = "School is required")
    private String school;

    private Integer range;

    private String components;

    @NotBlank(message = "Duration is required")
    private String duration;

    @NotBlank(message  = "Description is required")
    @Column(nullable = false, columnDefinition = "TEXT")
    private String description;

    @Builder.Default
    private Boolean concentration = false;

    @Builder.Default
    private Boolean ritual = false;

    @ElementCollection
    @CollectionTable(name = "spells_classes", joinColumns = @JoinColumn(name = "spell_id"))
    @Column(name = "class")
    private List<String> classes;

    @ManyToMany(mappedBy = "spells", fetch = FetchType.LAZY)
    @Builder.Default
    @ToString.Exclude
    @EqualsAndHashCode.Exclude
    private Set<Character> characters = new HashSet<>();
}

