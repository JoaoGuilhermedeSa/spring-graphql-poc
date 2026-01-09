package com.example.graphqlpoc.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "game_character")
public class Character {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;
    private String characterClass;
    private Integer level;

    @ManyToOne
    @JoinColumn(name = "guild_id")
    private Guild guild;

    public Character() {
    }

    public Character(Long id, String name, String characterClass, Integer level, Guild guild) {
        this.id = id;
        this.name = name;
        this.characterClass = characterClass;
        this.level = level;
        this.guild = guild;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getCharacterClass() {
        return characterClass;
    }

    public void setCharacterClass(String characterClass) {
        this.characterClass = characterClass;
    }

    public Integer getLevel() {
        return level;
    }

    public void setLevel(Integer level) {
        this.level = level;
    }

    public Guild getGuild() {
        return guild;
    }

    public void setGuild(Guild guild) {
        this.guild = guild;
    }
}
