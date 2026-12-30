# TalentBridge

## Projektbeskrivning

TalentBridge är ***ett tekniskt demonstrationsprojekt med databaskoppling*** med syftet att samla information om LIA-sökande studenter, företag och tillgängliga LIA-platser.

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
| Spring Boot | 4.2.1 |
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

### Ordinarie databaskonfiguration

Fil: `src/main/resources/application.properties`

```properties
spring.mongodb.uri=${MONGODB_URI}
spring.mongodb.database=TalentBridge
```

### Testkonfiguration

Fil: `src/test/resources/application.properties`

```properties
spring.mongodb.uri=${MONGODB_TEST_URI}
spring.mongodb.database=TalentBridge_Test
app.run.enabled=false
```

Inställningen `app.run.enabled=false` förhindrar tillsammans med kontrollen i `run()` att applikationens startkod
körs under testning.

### Loggning

Spring Boot-bannern är avstängd och loggnivån är satt till WARN för att begränsa konsolutskrifterna.
Varningar och felmeddelanden visas fortfarande.

## Applikationens funktionalitet

Applikationen demonstrerar kommunikation mellan Java och MongoDB genom Spring Data MongoDB.

Vid start av applikationen:

1. Skapas exempelobjekt för Student, Company och Internship.
2. Sparas objekten i respektive collection.
3. Hämtas samtliga dokument från respektive collection.
4. Skrivs dokumentens information ut i konsolen.

## Databasanvändare och behörigheter

Varje gruppmedlem använder två separata databasanvändare.

| Användare | Databas | Behörighet |
|---|---|---|
| Ordinarie användare | TalentBridge | readWrite |
| Testanvändare | TalentBridge_Test | readWrite |


## Repository-tester

Repository-testerna körs mot en separat testdatabas för att undvika att ordinarie data påverkas.

Varje repository testas genom två testfall:

- Ett giltigt dokument kan sparas och hämtas.
- Ett dokument som saknar ett obligatoriskt innehållsfält avvisas av databasens valideringsregler.

Testerna använder JUnit och Spring Data MongoDB.

Inför testkörningen måste miljövariabeln MONGODB_TEST_URI konfigureras.

## Arbetsprocess

- Utveckling sker i separata branches.
- Varje gruppmedlem ansvarar för sin dokumentklass, sitt repository och sina tester.
- Ändringar integreras i main genom Pull Requests.
- Pull Requests granskas av en annan gruppmedlem.
- Slutkontroll genomförs gemensamt.