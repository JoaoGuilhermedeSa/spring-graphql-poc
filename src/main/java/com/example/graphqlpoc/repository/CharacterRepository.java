package com.example.graphqlpoc.repository;

import com.example.graphqlpoc.entity.Character;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface CharacterRepository extends JpaRepository<Character, Long> {
    List<Character> findByGuildId(Long guildId);
}
