package com.feliperf.rpgapi.config;

import com.feliperf.rpgapi.model.Character;
import com.feliperf.rpgapi.model.Spell;
import com.feliperf.rpgapi.repository.CharacterRepository;
import com.feliperf.rpgapi.repository.SpellRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.Arrays;

@Configuration
@RequiredArgsConstructor
@Slf4j
public class DataSeeder {

    @Bean
    CommandLineRunner initDatabase(SpellRepository spellRepository, CharacterRepository characterRepository) {
        return args -> {
            // Check if data already exists
            if (spellRepository.count() > 0 || characterRepository.count() > 0) {
                log.info("Database already contains data. Skipping seed.");
                return;
            }

            log.info("Starting database seed...");

            // Create Spells
            Spell fireball = Spell.builder()
                    .name("Fireball")
                    .level(3)
                    .school("Evocation")
                    .range(150)
                    .components("V, S, M")
                    .duration("Instantaneous")
                    .description("A bright streak flashes from your pointing finger to a point you choose within range and then blossoms with a low roar into an explosion of flame. Each creature in a 20-foot-radius sphere centered on that point must make a Dexterity saving throw. A target takes 8d6 fire damage on a failed save, or half as much damage on a successful one.")
                    .concentration(false)
                    .ritual(false)
                    .classes(Arrays.asList("Wizard", "Sorcerer"))
                    .build();

            Spell magicMissile = Spell.builder()
                    .name("Magic Missile")
                    .level(1)
                    .school("Evocation")
                    .range(120)
                    .components("V, S")
                    .duration("Instantaneous")
                    .description("You create three glowing darts of magical force. Each dart hits a creature of your choice that you can see within range. A dart deals 1d4 + 1 force damage to its target. The darts all strike simultaneously, and you can direct them to hit one creature or several.")
                    .concentration(false)
                    .ritual(false)
                    .classes(Arrays.asList("Wizard", "Sorcerer"))
                    .build();

            Spell healingWord = Spell.builder()
                    .name("Healing Word")
                    .level(1)
                    .school("Evocation")
                    .range(60)
                    .components("V")
                    .duration("Instantaneous")
                    .description("A creature of your choice that you can see within range regains hit points equal to 1d4 + your spellcasting ability modifier. This spell has no effect on undead or constructs.")
                    .concentration(false)
                    .ritual(false)
                    .classes(Arrays.asList("Cleric", "Druid", "Bard"))
                    .build();

            Spell shield = Spell.builder()
                    .name("Shield")
                    .level(1)
                    .school("Abjuration")
                    .range(0)
                    .components("V, S")
                    .duration("1 round")
                    .description("An invisible barrier of magical force appears and protects you. Until the start of your next turn, you have a +5 bonus to AC, including against the triggering attack, and you take no damage from magic missile.")
                    .concentration(false)
                    .ritual(false)
                    .classes(Arrays.asList("Wizard", "Sorcerer"))
                    .build();

            Spell detectMagic = Spell.builder()
                    .name("Detect Magic")
                    .level(1)
                    .school("Divination")
                    .range(0)
                    .components("V, S")
                    .duration("Concentration, up to 10 minutes")
                    .description("For the duration, you sense the presence of magic within 30 feet of you. If you sense magic in this way, you can use your action to see a faint aura around any visible creature or object in the area that bears magic, and you learn its school of magic, if any.")
                    .concentration(true)
                    .ritual(true)
                    .classes(Arrays.asList("Wizard", "Cleric", "Druid", "Bard", "Paladin", "Ranger"))
                    .build();

            Spell lightningBolt = Spell.builder()
                    .name("Lightning Bolt")
                    .level(3)
                    .school("Evocation")
                    .range(100)
                    .components("V, S, M")
                    .duration("Instantaneous")
                    .description("A stroke of lightning forming a line 100 feet long and 5 feet wide blasts out from you in a direction you choose. Each creature in the line must make a Dexterity saving throw. A creature takes 8d6 lightning damage on a failed save, or half as much damage on a successful one.")
                    .concentration(false)
                    .ritual(false)
                    .classes(Arrays.asList("Wizard", "Sorcerer"))
                    .build();

            Spell cureWounds = Spell.builder()
                    .name("Cure Wounds")
                    .level(1)
                    .school("Evocation")
                    .range(0)
                    .components("V, S")
                    .duration("Instantaneous")
                    .description("A creature you touch regains a number of hit points equal to 1d8 + your spellcasting ability modifier. This spell has no effect on undead or constructs.")
                    .concentration(false)
                    .ritual(false)
                    .classes(Arrays.asList("Cleric", "Druid", "Paladin", "Ranger", "Bard"))
                    .build();

            Spell mistyStep = Spell.builder()
                    .name("Misty Step")
                    .level(2)
                    .school("Conjuration")
                    .range(0)
                    .components("V")
                    .duration("Instantaneous")
                    .description("Briefly surrounded by silvery mist, you teleport up to 30 feet to an unoccupied space that you can see.")
                    .concentration(false)
                    .ritual(false)
                    .classes(Arrays.asList("Wizard", "Sorcerer", "Warlock"))
                    .build();

            // Save spells
            spellRepository.saveAll(Arrays.asList(
                    fireball, magicMissile, healingWord, shield, detectMagic,
                    lightningBolt, cureWounds, mistyStep
            ));

            log.info("Seeded {} spells", 8);

            // Create Characters
            Character gandalf = Character.builder()
                    .name("Gandalf the Grey")
                    .race("Maiar")
                    .characterClass("Wizard")
                    .level(20)
                    .strength(12)
                    .dexterity(10)
                    .constitution(14)
                    .intelligence(20)
                    .wisdom(18)
                    .charisma(16)
                    .hp(120)
                    .build();
            gandalf.addSpell(fireball);
            gandalf.addSpell(detectMagic);
            gandalf.addSpell(shield);

            Character merlin = Character.builder()
                    .name("Merlin")
                    .race("Human")
                    .characterClass("Wizard")
                    .level(18)
                    .strength(10)
                    .dexterity(12)
                    .constitution(13)
                    .intelligence(20)
                    .wisdom(17)
                    .charisma(14)
                    .hp(100)
                    .build();
            merlin.addSpell(magicMissile);
            merlin.addSpell(lightningBolt);
            merlin.addSpell(detectMagic);

            Character elara = Character.builder()
                    .name("Elara Moonwhisper")
                    .race("Elf")
                    .characterClass("Cleric")
                    .level(10)
                    .strength(10)
                    .dexterity(14)
                    .constitution(12)
                    .intelligence(13)
                    .wisdom(18)
                    .charisma(15)
                    .hp(65)
                    .build();
            elara.addSpell(healingWord);
            elara.addSpell(cureWounds);
            elara.addSpell(detectMagic);

            Character thorin = Character.builder()
                    .name("Thorin Ironforge")
                    .race("Dwarf")
                    .characterClass("Fighter")
                    .level(8)
                    .strength(18)
                    .dexterity(12)
                    .constitution(16)
                    .intelligence(10)
                    .wisdom(12)
                    .charisma(10)
                    .hp(85)
                    .build();

            Character lyra = Character.builder()
                    .name("Lyra Stormcaller")
                    .race("Half-Elf")
                    .characterClass("Sorcerer")
                    .level(12)
                    .strength(8)
                    .dexterity(14)
                    .constitution(14)
                    .intelligence(12)
                    .wisdom(10)
                    .charisma(20)
                    .hp(72)
                    .build();
            lyra.addSpell(fireball);
            lyra.addSpell(magicMissile);
            lyra.addSpell(lightningBolt);
            lyra.addSpell(mistyStep);

            Character shadowblade = Character.builder()
                    .name("Shadowblade")
                    .race("Halfling")
                    .characterClass("Rogue")
                    .level(7)
                    .strength(10)
                    .dexterity(20)
                    .constitution(12)
                    .intelligence(14)
                    .wisdom(13)
                    .charisma(12)
                    .hp(52)
                    .build();

            // Save characters
            characterRepository.saveAll(Arrays.asList(
                    gandalf, merlin, elara, thorin, lyra, shadowblade
            ));

            log.info("Seeded {} characters", 6);
            log.info("Database seed completed successfully!");
        };
    }
}
