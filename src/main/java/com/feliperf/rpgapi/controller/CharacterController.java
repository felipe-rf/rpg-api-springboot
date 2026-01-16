package com.feliperf.rpgapi.controller;

import com.feliperf.rpgapi.dto.CharacterRequestDTO;
import com.feliperf.rpgapi.dto.CharacterResponseDTO;
import com.feliperf.rpgapi.dto.mapper.CharacterMapper;
import com.feliperf.rpgapi.model.Character;
import com.feliperf.rpgapi.model.Spell;
import com.feliperf.rpgapi.service.CharacterService;
import com.feliperf.rpgapi.service.SpellService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/characters")
public class CharacterController {

    private final CharacterService characterService;
    private final SpellService spellService;
    private final CharacterMapper characterMapper;

    public CharacterController(CharacterService characterService, SpellService spellService, CharacterMapper characterMapper) {
        this.characterService = characterService;
        this.spellService = spellService;
        this.characterMapper = characterMapper;
    }

    @PostMapping
    public ResponseEntity<CharacterResponseDTO> createCharacter(@Valid @RequestBody CharacterRequestDTO requestDTO) {
        Character character = characterMapper.toEntity(requestDTO);

        // Add spells if provided
        if (requestDTO.getSpellIds() != null && !requestDTO.getSpellIds().isEmpty()) {
            Set<Spell> spells = requestDTO.getSpellIds().stream()
                    .map(spellService::getById)
                    .collect(Collectors.toSet());
            character.setSpells(spells);
        }

        Character createdCharacter = characterService.createCharacter(character);
        CharacterResponseDTO responseDTO = characterMapper.toResponseDTO(createdCharacter);

        return ResponseEntity.status(HttpStatus.CREATED).body(responseDTO);
    }

    @GetMapping("/{id}")
    public ResponseEntity<CharacterResponseDTO> getCharacterById(@PathVariable Long id) {
        Character character = characterService.getById(id);
        CharacterResponseDTO responseDTO = characterMapper.toResponseDTO(character);
        return ResponseEntity.ok(responseDTO);
    }

    @GetMapping
    public ResponseEntity<List<CharacterResponseDTO>> getAllCharacters() {
        List<Character> characters = characterService.getAll();
        List<CharacterResponseDTO> responseDTOs = characters.stream()
                .map(characterMapper::toResponseDTO)
                .collect(Collectors.toList());
        return ResponseEntity.ok(responseDTOs);
    }

    @PutMapping("/{id}")
    public ResponseEntity<CharacterResponseDTO> updateCharacter(
            @PathVariable Long id,
            @Valid @RequestBody CharacterRequestDTO requestDTO) {
        Character updatedCharacter = characterMapper.toEntity(requestDTO);

        // Add spells if provided
        if (requestDTO.getSpellIds() != null) {
            Set<Spell> spells = requestDTO.getSpellIds().stream()
                    .map(spellService::getById)
                    .collect(Collectors.toSet());
            updatedCharacter.setSpells(spells);
        }

        Character character = characterService.updateCharacter(id, updatedCharacter);
        CharacterResponseDTO responseDTO = characterMapper.toResponseDTO(character);

        return ResponseEntity.ok(responseDTO);
    }

    @PatchMapping("/{id}/level-up")
    public ResponseEntity<CharacterResponseDTO> levelUpCharacter(@PathVariable Long id) {
        Character character = characterService.levelUp(id);
        CharacterResponseDTO responseDTO = characterMapper.toResponseDTO(character);
        return ResponseEntity.ok(responseDTO);
    }

    @PostMapping("/{characterId}/spells/{spellId}")
    public ResponseEntity<CharacterResponseDTO> addSpellToCharacter(
            @PathVariable Long characterId,
            @PathVariable Long spellId) {
        Character character = characterService.getById(characterId);
        Spell spell = spellService.getById(spellId);

        character.addSpell(spell);
        Character updatedCharacter = characterService.updateCharacter(characterId, character);
        CharacterResponseDTO responseDTO = characterMapper.toResponseDTO(updatedCharacter);

        return ResponseEntity.ok(responseDTO);
    }

    @DeleteMapping("/{characterId}/spells/{spellId}")
    public ResponseEntity<CharacterResponseDTO> removeSpellFromCharacter(
            @PathVariable Long characterId,
            @PathVariable Long spellId) {
        Character character = characterService.getById(characterId);
        Spell spell = spellService.getById(spellId);

        character.removeSpell(spell);
        Character updatedCharacter = characterService.updateCharacter(characterId, character);
        CharacterResponseDTO responseDTO = characterMapper.toResponseDTO(updatedCharacter);

        return ResponseEntity.ok(responseDTO);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteCharacter(@PathVariable Long id) {
        characterService.deleteCharacter(id);
        return ResponseEntity.noContent().build();
    }
}
