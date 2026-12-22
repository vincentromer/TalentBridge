# TalentBridge

## Projektbeskrivning

TalentBridge är en applikation med syftet att samla information om LIA-sökande studenter, företag och tillgängliga LIA-platser.

Projektets fokus ligger på databashantering med MongoDB, Spring Data MongoDB, repository-tester och samarbete i GitHub.

## Gruppmedlemmar och ansvarsfördelning

| Gruppmedlem | Dokumentklass | Collection |
|---|---|---|
| Katherine | Student | students |
| Vincent | Company | companies |
| Katharina | Internship | internships |

## Teknisk konfiguration

| Område | Konfiguration |
|---|---|
| Java | 25 |
| Spring Boot | 4.2.3 |
| Byggverktyg | Maven |
| Databas | MongoDB Atlas |
| Ramverk | Spring Data MongoDB |
| Grundpaket | se.iths.talentbridge |

## Databaser

| Databas | Namn |
|---|---|
| Ordinarie databas | TalentBridge |
| Testdatabas | TalentBridge_Test |

Varje gruppmedlem använder ett eget Atlas-kluster, egna databasanvändare och egna anslutningsuppgifter.

Samtliga collections ska finnas i båda databaserna med identiska valideringsregler.

## Databasstruktur

### Student

**Ansvarig:** Katherine  
**Dokumentklass:** Student  
**Collection:** students  

| Fält | Java-datatyp | BSON-datatyp | Obligatoriskt |
|---|---|---|---|
| id | String | objectId | Nej |
| name | String | string | Ja |
| email | String | string | Nej |
| education | String | string | Nej |
| skills | List<String> | array | Nej |
| location | String | string | Nej |


**Valideringsregel:**

```json
{
  "$jsonSchema": {
    "required": ["name"],
    "properties": {
      "name": {
        "bsonType": "string"
      }
    }
  }
}
```

### Company

**Ansvarig:** Vincent  
**Dokumentklass:** Company  
**Collection:** companies  

| Fält | Java-datatyp | BSON-datatyp | Obligatoriskt |
|---|---|---|---|
| id      | String              | objectId             | Ja               |
| name     | String             | string             | Ja              |
| location     | String              | string              | Nej               |
| industry     | String             | string              | Nej               |
| acceptsInterns      | Boolean            | bool             | Nej              |


**Valideringsregel:**

```json
{
  "$jsonSchema": {
    "required": ["name"],
    "properties": {
      "name": {
        "bsonType": "string"
      }
    }
  }
}
```

### Internship

**Ansvarig:** Katharina  
**Dokumentklass:** Internship  
**Collection:** internships  

| Fält | Java-datatyp | BSON-datatyp | Obligatoriskt |
|---|---|---|---|
| id | String | objectId | Ja |
| title | String | string | Ja |
| companyName | String | string | Nej |
| location | String | string | Nej |
| open | Boolean | bool | Nej |

**Valideringsregel:**

```json
{
  "$jsonSchema": {
    "required": ["title"],
    "properties": {
      "title": {
        "bsonType": "string"
      }
    }
  }
}
```

### Gemensamma valideringsinställningar

- Validation Action: Error
- Validation Level: Strict

Obligatoriska innehållsfält får inte saknas eller vara null. Tomma strängar är tillåtna.

## Miljövariabler

| Miljövariabel | Användning |
|---|---|
| MONGODB_URI | Anslutning till ordinarie databas |
| MONGODB_TEST_URI | Anslutning till testdatabas |

Varje gruppmedlem konfigurerar sina egna miljövariabler. Inloggningsuppgifter får inte sparas i GitHub-repositoryt.

## Repository-tester

Varje gruppmedlem ansvarar för två tester:

1. Kontrollera att ett giltigt dokument kan sparas och hämtas.
2. Kontrollera att databasvalideringen förhindrar att ett dokument sparas när det obligatoriska fältet är null.

## Arbetsprocess

- Utveckling sker i separata branches.
- Ändringar förs till main genom Pull Requests.
- Varje Pull Request granskas av en annan gruppmedlem.
- Varje gruppmedlem ansvarar för minst två individuella branches: en för modell och repository samt en för tester.
