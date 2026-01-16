package com.feliperf.rpgapi.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.*;
import java.util.HashSet;
import java.util.Set;

@Entity
@Table(name = "characters")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Character {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "Name is required")
    @Size(max = 100)
    @Column(nullable = false, length = 100)
    private String name;

    @NotBlank(message = "Race is required")
    @Size(max = 50)
    @Column(nullable = false, length = 50)
    private String race;

    @NotBlank(message = "Class is required")
    @Size(max = 50)
    @Column(nullable = false, length = 50)
    private String characterClass;

    @Min(value = 1, message = "Min level is 1")
    @Max(value = 20, message = "Max level is 20")
    @Column(nullable = false)
    private Integer level;

    @Min(value = 1)
    @Max(value = 20)
    private Integer strength;

    @Min(value = 1)
    @Max(value = 20)
    private Integer dexterity;

    @Min(value = 1)
    @Max(value = 20)
    private Integer constitution;

    @Min(value = 1)
    @Max(value = 20)
    private Integer intelligence;

    @Min(value = 1)
    @Max(value = 20)
    private Integer wisdom;

    @Min(value = 1)
    @Max(value = 20)
    private Integer charisma;

    @Min(value = 1)
    private Integer hp;

    @ManyToMany(fetch = FetchType.LAZY)
    @JoinTable(
            name = "characters_spells",
            joinColumns = @JoinColumn(name = "character_id"),
            inverseJoinColumns = @JoinColumn(name = "spell_id")
    )
    @Builder.Default
    private Set<Spell> spells = new HashSet<>();

    public void addSpell(Spell spell) {
        this.spells.add(spell);
        spell.getCharacters().add(this);
    }

    public void removeSpell(Spell spell) {
        this.spells.remove(spell);
        spell.getCharacters().remove(this);
    }
}

