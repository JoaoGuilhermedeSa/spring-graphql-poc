package com.example.graphqlpoc.controller;

import com.example.graphqlpoc.entity.Character;
import com.example.graphqlpoc.entity.Guild;
import com.example.graphqlpoc.repository.CharacterRepository;
import com.example.graphqlpoc.repository.GuildRepository;
import org.springframework.graphql.data.method.annotation.Argument;
import org.springframework.graphql.data.method.annotation.MutationMapping;
import org.springframework.graphql.data.method.annotation.QueryMapping;
import org.springframework.stereotype.Controller;

import java.util.List;
import java.util.Optional;

@Controller
public class GraphqlController {

    private final CharacterRepository characterRepository;
    private final GuildRepository guildRepository;

    public GraphqlController(CharacterRepository characterRepository, GuildRepository guildRepository) {
        this.characterRepository = characterRepository;
        this.guildRepository = guildRepository;
    }

    @QueryMapping
    public List<Character> characters() {
        return characterRepository.findAll();
    }

    @QueryMapping
    public Optional<Character> characterById(@Argument Long id) {
        return characterRepository.findById(id);
    }

    @QueryMapping
    public List<Guild> guilds() {
        return guildRepository.findAll();
    }

    @MutationMapping
    public Character createCharacter(@Argument String name, @Argument String characterClass, @Argument Integer level, @Argument Long guildId) {
        Character character = new Character();
        character.setName(name);
        character.setCharacterClass(characterClass);
        character.setLevel(level);

        if (guildId != null) {
             guildRepository.findById(guildId).ifPresent(character::setGuild);
        }

        return characterRepository.save(character);
    }

    @MutationMapping
    public Guild createGuild(@Argument String name) {
        Guild guild = new Guild();
        guild.setName(name);
        return guildRepository.save(guild);
    }

    @MutationMapping
    public Character joinGuild(@Argument Long characterId, @Argument Long guildId) {
        Character character = characterRepository.findById(characterId)
                .orElseThrow(() -> new RuntimeException("Character not found"));
        Guild guild = guildRepository.findById(guildId)
                .orElseThrow(() -> new RuntimeException("Guild not found"));

        character.setGuild(guild);
        return characterRepository.save(character);
    }

}
