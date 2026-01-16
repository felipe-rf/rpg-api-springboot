package com.feliperf.rpgapi.controller;

import com.feliperf.rpgapi.dto.SpellRequestDTO;
import com.feliperf.rpgapi.dto.SpellResponseDTO;
import com.feliperf.rpgapi.dto.mapper.SpellMapper;
import com.feliperf.rpgapi.model.Spell;
import com.feliperf.rpgapi.service.SpellService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/spells")
public class SpellController {

    private final SpellService spellService;
    private final SpellMapper spellMapper;

    public SpellController(SpellService spellService, SpellMapper spellMapper) {
        this.spellService = spellService;
        this.spellMapper = spellMapper;
    }

    @PostMapping
    public ResponseEntity<SpellResponseDTO> createSpell(@Valid @RequestBody SpellRequestDTO requestDTO) {
        Spell spell = spellMapper.toEntity(requestDTO);
        Spell createdSpell = spellService.createSpell(spell);
        SpellResponseDTO responseDTO = spellMapper.toResponseDTO(createdSpell);

        return ResponseEntity.status(HttpStatus.CREATED).body(responseDTO);
    }

    @GetMapping("/{id}")
    public ResponseEntity<SpellResponseDTO> getSpellById(@PathVariable Long id) {
        Spell spell = spellService.getById(id);
        SpellResponseDTO responseDTO = spellMapper.toResponseDTO(spell);
        return ResponseEntity.ok(responseDTO);
    }

    @GetMapping
    public ResponseEntity<List<SpellResponseDTO>> getAllSpells() {
        List<Spell> spells = spellService.getAll();
        List<SpellResponseDTO> responseDTOs = spells.stream()
                .map(spellMapper::toResponseDTO)
                .collect(Collectors.toList());
        return ResponseEntity.ok(responseDTOs);
    }

    @GetMapping("/search")
    public ResponseEntity<List<SpellResponseDTO>> searchSpellsByName(@RequestParam String name) {
        List<Spell> spells = spellService.searchByName(name);
        List<SpellResponseDTO> responseDTOs = spells.stream()
                .map(spellMapper::toResponseDTO)
                .collect(Collectors.toList());
        return ResponseEntity.ok(responseDTOs);
    }

    @PutMapping("/{id}")
    public ResponseEntity<SpellResponseDTO> updateSpell(
            @PathVariable Long id,
            @Valid @RequestBody SpellRequestDTO requestDTO) {
        Spell updatedSpell = spellMapper.toEntity(requestDTO);
        Spell spell = spellService.updateSpell(id, updatedSpell);
        SpellResponseDTO responseDTO = spellMapper.toResponseDTO(spell);

        return ResponseEntity.ok(responseDTO);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteSpell(@PathVariable Long id) {
        spellService.deleteSpell(id);
        return ResponseEntity.noContent().build();
    }
}
