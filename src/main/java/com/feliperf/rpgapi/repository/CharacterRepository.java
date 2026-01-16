package com.feliperf.rpgapi.repository;

import com.feliperf.rpgapi.model.Character;
import com.feliperf.rpgapi.model.Spell;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface CharacterRepository extends JpaRepository<Character, Long> {
    Optional<Spell> findByName(String name);
}
