# Spring Boot GraphQL POC

This project is a Proof of Concept (POC) for a Spring Boot application utilizing GraphQL to manage Characters and Guilds.

## Technologies Used
- **Java 17**
- **Spring Boot 3.4.1**
- **Spring for GraphQL**
- **Spring Data JPA**
- **H2 Database** (In-memory)

## Getting Started

### Prerequisites
- JDK 17
- Maven 3.x

### Running the Application
To start the application, run the following command in the terminal:
```bash
mvn spring-boot:run
```

### Accessing the API

- **GraphQL Interface:**: [http://localhost:8080/graphql]


## Sample GraphQL Operations

### Mutations

#### Create a Guild
```graphql
mutation {
  createGuild(name: "Knights of the Round Table") {
    id
    name
  }
}
```

#### Create a Character
```graphql
mutation {
  createCharacter(name: "Arthur", characterClass: "Paladin", level: 10, guildId: 1) {
    id
    name
    characterClass
    level
    guild {
      name
    }
  }
}
```

#### Join a Guild
```graphql
mutation {
  joinGuild(characterId: 1, guildId: 1) {
    id
    name
    guild {
      name
    }
  }
}
```

### Queries

#### List all Characters
```graphql
  query {
    characters {
      id
      name
      characterClass
      level
      guild {
        name
      }
    }
  }
```

#### List all Guilds with their Members
```graphql
query {
  guilds {
    id
    name
    members {
      name
      characterClass
    }
  }
}
```

#### Get Character by ID
```graphql
query {
  characterById(id: 1) {
    name
    characterClass
    guild {
      name
    }
  }
}
```
