package com.feliperf.rpgapi.repository;

import com.feliperf.rpgapi.model.Spell;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface SpellRepository extends JpaRepository<Spell,Long> {

    Optional<Spell> findByName(String name);

    List<Spell> findByLevel(Integer spellLevel);
    List<Spell> findBySchool(Integer spellSchool);
    List<Spell> findByLevelBetween(Integer min, Integer max);
    List<Spell> findByNameContainingIgnoreCase(String name);
    List<Spell> findByRitual(Boolean ritual);
    List<Spell> findByConcentration(Boolean Concentration);
    List<Spell> findByClassesContaining(String characterClass);
    List<Spell> findByClassesIn(List<String> classes);
}
