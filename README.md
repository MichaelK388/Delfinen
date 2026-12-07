# Delfinen

Et Java-baseret CRUD-program udviklet som en del af 1. semester på datamatikeruddannelsen ved Erhvervsakademi København (EK).

Programmet er udviklet til svømmeklubben Delfinen og skal hjælpe klubben med at administrere medlemmer, kontingenter, betalinger og svømmeresultater.

## Gruppen

| Fornavn | GitHub |
|---|---|
| Fatima | [biskins](https://github.com/biskins) |
| William | [WilliamLange123](https://github.com/WilliamLange123) |
| Issa | [Issatjr-glitch](https://github.com/Issatjr-glitch) |
| Michael | [MichaelK388](https://github.com/MichaelK388) |


### Links

- [Projektbeskrivelse](https://github.com/EK-DAT-GBG-1SEM-E26AB/DAT-GBG-DA-E26AB/blob/main/projekter/delfinen/readme.md) – den oprindelige opgavebeskrivelse og krav til systemet.
- [User stories](docs/user-stories.md) – oversigt over user stories, acceptkriterier og status.
- [GitHub Projects](https://github.com/users/MichaelK388/projects/1/views/1?filterQuery=)



## Teknologier

- Java
- Maven
- JUnit til tests

## Sådan startes programmet

Programmet startes fra klassen `Main`.

### I IntelliJ IDEA

1. Åbn projektet i IntelliJ IDEA.
2. Find `src/main/java/Main.java`.
3. Åbn klassen `Main`.
4. Kør programmets `main`-metode ved at trykke på den grønne Run-knap.

## Test

Projektets tests kan køres med Maven via Maven-vinduet i IntelliJ IDEA under **Lifecycle → test**.

## Projektstruktur

Projektet er organiseret i følgende hovedpakker:

| Pakke | Beskrivelse |
|---|---|
| `domain` | Indeholder programmets domæneklasser og datamodeller. |
| `service` | Indeholder programmets forretningslogik og services. |
| `ui` | Indeholder brugergrænsefladen. |
| `src/test` | Indeholder projektets automatiserede tests. |
| `docs` | Indeholder projektdokumentation, herunder user stories. |

