package com.feliperf.rpgapi.service;

import com.feliperf.rpgapi.exception.EntityNotFoundException;
import com.feliperf.rpgapi.exception.InvalidValueException;
import com.feliperf.rpgapi.model.Character;
import com.feliperf.rpgapi.repository.CharacterRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

import static java.lang.Math.min;


@Service
public class CharacterService {
    private final CharacterRepository characterRepository;

    public CharacterService(CharacterRepository characterRepository){
        this.characterRepository = characterRepository;
    }

    //----------------------------------------------
    //Create
    //----------------------------------------------

    @Transactional
    public Character createCharacter(Character character){
        validateAttribute(character.getDexterity(),"Dex");
        validateAttribute(character.getStrength(),"Str");
        validateAttribute(character.getIntelligence(),"Int");
        validateAttribute(character.getWisdom(),"Wis");
        validateAttribute(character.getCharisma(),"Char");
        validateAttribute(character.getConstitution(),"Con");
        validateAttribute(character.getLevel(),"Level");
        if(character.getHp() == null || character.getHp() < 1){
            character.setHp(1);
        }

        return characterRepository.save(character);
    }

    //----------------------------------------------
    //Read
    //----------------------------------------------

    @Transactional(readOnly = true)
    public Character getById(Long id){
        return characterRepository.findById(id).orElseThrow(() -> new EntityNotFoundException("Character id:" + id + "not found"));
    }

    @Transactional(readOnly = true)
    public List<Character> getAll(){
        return characterRepository.findAll();
    }

    //----------------------------------------------
    //Update
    //----------------------------------------------

    @Transactional
    public Character updateCharacter(Long id, Character updatedCharacter){
        Character character = getById(id);
        if(updatedCharacter.getName() != null && updatedCharacter.getName().equals(character.getName())){
            character.setName(updatedCharacter.getName());
        }

        if(updatedCharacter.getRace()!= null){
            character.setRace(updatedCharacter.getRace());
        }
        if(updatedCharacter.getCharacterClass()!= null){
            character.setCharacterClass(updatedCharacter.getCharacterClass());
        }
        validateAttribute(character.getDexterity(),"Dex");
        validateAttribute(character.getStrength(),"Str");
        validateAttribute(character.getIntelligence(),"Int");
        validateAttribute(character.getWisdom(),"Wis");
        validateAttribute(character.getCharisma(),"Char");
        validateAttribute(character.getConstitution(),"Con");
        validateAttribute(character.getLevel(),"Level");
        character.setDexterity(updatedCharacter.getDexterity());
        character.setStrength(updatedCharacter.getStrength());
        character.setIntelligence(updatedCharacter.getIntelligence());
        character.setWisdom(updatedCharacter.getWisdom());
        character.setCharisma(updatedCharacter.getCharisma());
        character.setConstitution(updatedCharacter.getConstitution());
        character.setLevel(updatedCharacter.getLevel());

        if (updatedCharacter.getHp() != null && updatedCharacter.getHp() > 1){
            character.setHp(updatedCharacter.getHp());
        }
        return characterRepository.save(character);
    }

    @Transactional
    public Character levelUp(Long id){
        Character character = getById(id);
        character.setLevel(min(20,character.getLevel()+1));
        return characterRepository.save(character);
    }


    //----------------------------------------------
    //Delete
    //----------------------------------------------

    @Transactional
    public void deleteCharacter(Long id){
        Character character = getById(id);
        character.getSpells().clear();
        characterRepository.save(character);
        characterRepository.deleteById(id);
    }

    //----------------------------------------------
    //Aux Methods
    //----------------------------------------------

    private void validateAttribute(Integer value, String name){
        if(value == null || value < 1 || value > 20){
            throw new InvalidValueException(
                    name + "must be between 1 and 20."
            );
        }
    }

}
