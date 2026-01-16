package com.feliperf.rpgapi.service;

import com.feliperf.rpgapi.exception.EntityNotFoundException;
import com.feliperf.rpgapi.model.Spell;
import com.feliperf.rpgapi.repository.SpellRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class SpellService {

    private final SpellRepository spellRepository;

    public SpellService(SpellRepository spellRepository){
        this.spellRepository = spellRepository;
    }

    //----------------------------------------------
    //Create
    //----------------------------------------------

    @Transactional
    public Spell createSpell(Spell spell){
        if(spellRepository.findByName(spell.getName()).isPresent()){
            throw new RuntimeException("There is already a spell called" + spell.getName());
        }
        return spellRepository.save(spell);
    }

    //----------------------------------------------
    //Read
    //----------------------------------------------

    @Transactional(readOnly = true)
    public Spell getById(Long id){
        return spellRepository.findById(id).orElseThrow(() -> new EntityNotFoundException("Spell id:" + id + "not found"));
    }

    @Transactional(readOnly = true)
    public List<Spell> getAll(){
        return spellRepository.findAll();
    }

    @Transactional(readOnly = true)
    public List<Spell> searchByName(String name) {
        return spellRepository.findByNameContainingIgnoreCase(name);
    }

    //----------------------------------------------
    //Update
    //----------------------------------------------

    @Transactional
    public Spell updateSpell(Long id, Spell updatedSpell) {
        Spell spell = getById(id);

        spell.setName(updatedSpell.getName());
        spell.setLevel(updatedSpell.getLevel());
        spell.setSchool(updatedSpell.getSchool());
        spell.setRange(updatedSpell.getRange());
        spell.setComponents(updatedSpell.getComponents());
        spell.setDuration(updatedSpell.getDuration());
        spell.setDescription(updatedSpell.getDescription());
        spell.setConcentration(updatedSpell.getConcentration());
        spell.setRitual(updatedSpell.getRitual());
        spell.setClasses(updatedSpell.getClasses());

        return spellRepository.save(spell);
    }

    //----------------------------------------------
    //Delete
    //----------------------------------------------

    @Transactional
    public void deleteSpell(Long id){
        Spell spell = getById(id);
        spell.getCharacters().clear();
        spellRepository.save(spell);
        spellRepository.deleteById(id);
    }

}
