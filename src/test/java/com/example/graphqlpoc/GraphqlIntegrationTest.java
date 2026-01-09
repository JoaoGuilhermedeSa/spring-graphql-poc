package com.example.graphqlpoc;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.graphql.tester.AutoConfigureGraphQlTester;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.graphql.test.tester.GraphQlTester;
import org.springframework.test.annotation.DirtiesContext;

@SpringBootTest
@AutoConfigureGraphQlTester
@DirtiesContext(classMode = DirtiesContext.ClassMode.AFTER_EACH_TEST_METHOD)
public class GraphqlIntegrationTest {

    @Autowired
    private GraphQlTester graphQlTester;

    @Test
    void shouldCreateAndRetrieveGuild() {
        String mutation = """
            mutation {
                createGuild(name: "Adventurers") {
                    id
                    name
                }
            }
        """;

        graphQlTester.document(mutation)
                .execute()
                .path("createGuild.name").entity(String.class).isEqualTo("Adventurers")
                .path("createGuild.id").hasValue();
    }

    @Test
    void shouldCreateAndRetrieveCharacter() {
        String mutation = """
            mutation {
                createCharacter(name: "Hero", characterClass: "Warrior", level: 1) {
                    id
                    name
                    characterClass
                    level
                }
            }
        """;

        graphQlTester.document(mutation)
                .execute()
                .path("createCharacter.name").entity(String.class).isEqualTo("Hero")
                .path("createCharacter.characterClass").entity(String.class).isEqualTo("Warrior")
                .path("createCharacter.level").entity(Integer.class).isEqualTo(1)
                .path("createCharacter.id").hasValue();
    }

    @Test
    void shouldJoinGuild() {
        // 1. Create Guild
        String createGuild = """
            mutation {
                createGuild(name: "Mages Guild") {
                    id
                }
            }
        """;
        
        String guildId = graphQlTester.document(createGuild)
                .execute()
                .path("createGuild.id").entity(String.class).get();

        // 2. Create Character
        String createCharacter = """
            mutation {
                createCharacter(name: "Gandalf", characterClass: "Wizard", level: 99) {
                    id
                }
            }
        """;

        String characterId = graphQlTester.document(createCharacter)
                .execute()
                .path("createCharacter.id").entity(String.class).get();

        // 3. Join Guild
        String joinGuild = String.format("""
            mutation {
                joinGuild(characterId: "%s", guildId: "%s") {
                    id
                    name
                    guild {
                        id
                        name
                    }
                }
            }
        """, characterId, guildId);

        graphQlTester.document(joinGuild)
                .execute()
                .path("joinGuild.guild.name").entity(String.class).isEqualTo("Mages Guild");
    }

    @Test
    void shouldListCharacters() {
        String createCharacter1 = """
            mutation {
                createCharacter(name: "Char1", characterClass: "Rogue", level: 5) { id }
            }
        """;
        String createCharacter2 = """
            mutation {
                createCharacter(name: "Char2", characterClass: "Paladin", level: 10) { id }
            }
        """;

        graphQlTester.document(createCharacter1).execute();
        graphQlTester.document(createCharacter2).execute();

        String query = """
            query {
                characters {
                    name
                }
            }
        """;

        graphQlTester.document(query)
                .execute()
                .path("characters").entityList(Object.class).hasSize(2);
    }
}
