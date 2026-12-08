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
- [GitHub Projects](https://github.com/users/MichaelK388/projects/1/views/1?filterQuery=) – Product Backlog
- [Whiteboard](https://whiteboard.cloud.microsoft/me/whiteboards/p/c3BvOmh0dHBzOi8vZXJodmVydnNha2FkZW1pa2Jlbmhhdm4tbXkuc2hhcmVwb2ludC5jb20vcGVyc29uYWwvd2lsYTEwMDBfc3R1ZF9la19kaw%3d%3d/b!xT1HhBxq8kqz_PeDQcJgV33H3Xt1Kl5KuITVbmZgrAi3gIF-zzXqR4cUjWbGfPyx/01E7AM2IZ33K2CUQ3BRJFJZZROYHCCDZTA?fromShare=true) – vores board.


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
| `src/test` | Indeholder projektets tests. |
| `docs` | Indeholder projektdokumentation, herunder user stories. |


## Funktionelle Krav
Nedenstående oversigt følger kravene i projektbeskrivelsen. Status skal afspejle den funktionalitet, der er implementeret og afprøvet i den afleverede version.

### Status
- Færdig: Implementeret og afprøvet.
- Delvist færdig: Noget af funktionaliteten mangler eller er ikke fuldt afprøvet.
- Ikke færdig: Ikke implementeret.
- Ikke vurderet: Status skal bekræftes af gruppen.

| Krav | Beskrivelse | Status |
|---|---|---|
| F1 | Formanden kan oprette et medlem med navn, fødselsdato og aktivitetsform: aktivt eller passivt medlemskab, og for aktive medlemmer motionist eller konkurrencesvømmer. | Færdig |
| F2 | Når formanden opretter en konkurrencesvømmer, vælges én eller flere af de fire discipliner. Man kan ikke oprette en konkurrencesvømmer uden disciplin. | Færdig |
| F3 | Systemet giver hvert nyt medlem et unikt medlemsnummer. | Færdig |
| F4 | Formanden kan se en liste over alle medlemmer med medlemsnummer, navn, alder, junior/senior og aktivitetsform (passiv, motionist eller konkurrencesvømmer). | Færdig |
| F5 | Kassereren kan se hvert medlems årlige kontingent, beregnet efter reglerne ovenfor. | Færdig |
| F6 | Kassereren kan se den forventede samlede kontingentindtægt. | Færdig |
| F7 | Kassereren kan registrere, at et medlem har betalt årets kontingent. | Færdig |
| F8 | Kassereren kan se en liste over medlemmer i restance med medlemsnummer, navn og det beløb, de skylder. | Færdig |
| F9 | Træneren kan se juniorholdet og seniorholdet hver for sig: hvilke konkurrencesvømmere der er på holdet, og hvilke discipliner de er aktive i. | Færdig |
| F10 | Træneren kan registrere en træningstid for en konkurrencesvømmer i en disciplin med dato. Er tiden bedre end svømmerens hidtil bedste i disciplinen, bliver den ny bedste tid. Ellers beholdes den gamle, og træneren får det at vide. | Færdig |
| F11 | Træneren kan registrere et stævneresultat for en konkurrencesvømmer: stævnets navn, dato, disciplin, placering og tid. | Færdig |
| F12 | Træneren kan se én konkurrencesvømmers resultater: bedste træningstid (med dato) i hver disciplin og alle stævneresultater. | Færdig |
| F13 | Træneren kan vælge en disciplin og se top 5 for juniorer og top 5 for seniorer, med navn, tid og dato. | Færdig |
| F14 | 	Alle data (medlemmer, betalinger og resultater) gemmes i tekstfiler og indlæses, når programmet starter. Lukker man programmet og starter det igen, er intet gået tabt. | Færdig |


### Frivillige udvidelser
| ID | Udvidelse | Status |
|---|---|---|
| U1 | Formanden kan rette et medlems oplysninger, fx skifte mellem aktiv og passiv, motionist og konkurrencesvømmer, eller ændre discipliner. | Ikke færdig |
| U2 | Formanden kan melde et medlem ud. | Ikke færdig |
| U3 | Kassereren kan starte et nyt kontingentår, så alle står som ikke-betalt igen. | Ikke færdig |
| U4 | Hvert hold har en træner, hvis navn vises på holdoversigten. | Ikke færdig |
| U5 | Top 5 beregnes ud fra den bedste af både trænings- og stævnetider. | Ikke færdig |
| U6 | Formanden kan søge efter et medlem på navn. | Ikke færdig |
| U7 | Medlemslisten kan sorteres efter navn, alder eller medlemsnummer. | Ikke færdig |
| U8 | Brugeren vælger rolle ved opstart og ser kun sin egen menu. | Ikke færdig |
| U9 | Kassereren kan se, hvor meget der er indbetalt indtil nu, og hvor meget der mangler. | Ikke færdig |
