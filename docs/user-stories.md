# User stories – Delfinen

Dette dokument beskriver systemets user stories, deres acceptkriterier og status.

**Statusforklaring:**
- ✅ Færdig
- ❌ Ikke nået
- 🟡 Afventer bekræftelse (fjernes efter rettelse/afklaring)

---

## Formanden

### US1 – Opret medlem 🟡 Afventer bekræftelse

Som formand vil jeg kunne oprette et nyt medlem med navn, fødselsdato og medlemsform, så klubben kan registrere nye medlemmer.

**Acceptkriterier:**
- Givet at formanden indtaster gyldige medlemsoplysninger, når medlemmet oprettes, så bliver medlemmet registreret.
- Givet at et medlem oprettes, så får medlemmet et unikt medlemsnummer.
- Givet at medlemmet er en konkurrencesvømmer, så skal der vælges mindst én svømmedisciplin.

**Krav:** F1, F2, F3

### US2 – Se alle medlemmer 🟡 Afventer bekræftelse

Som formand vil jeg kunne se en liste over alle medlemmer, så jeg kan få et samlet overblik over klubbens medlemmer.

**Acceptkriterier:**
- Givet at der findes medlemmer i systemet, når formanden vælger at se alle medlemmer, så vises en liste over medlemmerne.
- Listen viser medlemsnummer, navn, alder, junior/senior og aktivitetsform.

**Krav:** F4

---

## Kassereren

### US3 – Se årligt kontingent 🟡 Afventer bekræftelse

Som kasserer vil jeg kunne se hvert medlems årlige kontingent, så jeg kan holde styr på, hvad medlemmerne skal betale.

**Acceptkriterier:**
- Givet et aktivt juniormedlem, så er det årlige kontingent 1.000 kr.
- Givet et aktivt seniormedlem under 60 år, så er det årlige kontingent 1.600 kr.
- Givet et aktivt medlem på 60 år eller derover, så er kontingentet 1.200 kr.
- Givet et passivt medlem, så er kontingentet 500 kr. uanset alder.

**Krav:** F5

### US4 – Se samlet forventet kontingentindtægt 🟡 Afventer bekræftelse

Som kasserer vil jeg kunne se den samlede forventede kontingentindtægt, så jeg kan få overblik over klubbens forventede indtægter.

**Acceptkriterier:**
- Givet at klubben har medlemmer, når kassereren vælger at se den samlede forventede kontingentindtægt, så vises summen af medlemmernes årlige kontingenter.
- Summen omfatter både medlemmer, der har betalt, og medlemmer, der ikke har betalt.

**Krav:** F6

### US5 – Registrere kontingentbetaling 🟡 Afventer bekræftelse

Som kasserer vil jeg kunne registrere, at et medlem har betalt sit kontingent, så jeg kan holde styr på, hvem der har betalt.

**Acceptkriterier:**
- Givet at et medlem endnu ikke har betalt, når kassereren registrerer betalingen, så bliver medlemmet markeret som betalt.
- Betalingsstatus skal kunne bruges til at afgøre, om medlemmet er i restance.

**Krav:** F7

### US6 – Se medlemmer i restance 🟡 Afventer bekræftelse

Som kasserer vil jeg kunne se en liste over medlemmer i restance, så jeg kan følge op på manglende kontingentbetalinger.

**Acceptkriterier:**
- Givet at et medlems kontingent ikke er registreret som betalt, så vises medlemmet på restancelisten.
- Listen viser medlemsnummer, navn og det beløb, medlemmet skylder.
- Medlemmer, der har betalt, vises ikke på restancelisten.

**Krav:** F8

---

## Træneren

### US7 – Se junior- og seniorhold 🟡 Afventer bekræftelse

Som træner vil jeg kunne se klubbens junior- og seniorhold hver for sig, så jeg kan få overblik over konkurrencesvømmerne.

**Acceptkriterier:**
- Givet at der findes konkurrencesvømmere, så kan træneren se juniorholdet og seniorholdet hver for sig.
- Holdoversigten viser, hvilke discipliner svømmerne er aktive i.
- Motionister og passive medlemmer indgår ikke i konkurrenceholdene.

**Krav:** F9

### US8 – Registrere træningstid 🟡 Afventer bekræftelse

Som træner vil jeg kunne registrere en svømmers træningstid i en disciplin, så jeg kan følge svømmerens udvikling.

**Acceptkriterier:**
- Givet en konkurrencesvømmer, når træneren registrerer en træningstid i en aktiv disciplin med dato, så bliver tiden registreret.
- Hvis den nye tid er bedre end svømmerens hidtil bedste tid i disciplinen, bliver den nye tid den bedste.
- Hvis tiden ikke er bedre, beholdes den hidtidige bedste tid, og træneren får besked.
- En tid kan ikke registreres i en disciplin, som svømmeren ikke er aktiv i.

**Krav:** F10

### US9 – Registrere stævneresultat 🟡 Afventer bekræftelse

Som træner vil jeg kunne registrere en konkurrencesvømmers stævneresultat, så klubbens resultater fra konkurrencer bliver gemt.

**Acceptkriterier:**
- Givet en konkurrencesvømmer, når træneren registrerer et stævneresultat, så registreres stævnets navn, dato, disciplin, placering og tid.
- En tid kan ikke registreres i en disciplin, som svømmeren ikke er aktiv i.

**Krav:** F11

### US10 – Se svømmers resultater 🟡 Afventer bekræftelse

Som træner vil jeg kunne se en konkurrencesvømmers trænings- og stævneresultater, så jeg kan følge svømmerens præstationer.

**Acceptkriterier:**
- Givet en konkurrencesvømmer, når træneren vælger svømmeren, så vises svømmerens bedste træningstid med dato i hver disciplin.
- Alle svømmerens stævneresultater vises med relevante oplysninger.

**Krav:** F12

### US11 – Se Top 5 🟡 Afventer bekræftelse

Som træner vil jeg kunne se de fem hurtigste svømmere i en valgt disciplin, så jeg kan vurdere, hvilke svømmere der præsterer bedst.

**Acceptkriterier:**
- Givet at træneren vælger en disciplin, så vises en Top 5-liste for juniorer og en separat Top 5-liste for seniorer.
- Kun konkurrencesvømmere, der er aktive i den valgte disciplin, og som har en registreret træningstid i disciplinen, medtages.
- Svømmerens bedste træningstid i disciplinen anvendes.
- Svømmerne sorteres med den hurtigste tid først.
- Hver svømmer vises højst én gang på hver liste.
- Listerne viser navn, tid og dato.
- Hvis færre end fem svømmere opfylder kriterierne, vises de svømmere, der opfylder kriterierne.

**Krav:** F13


---

## Alle brugere

### US12 – Automatisk lagring og indlæsning 🟡 Under udvikling

Som bruger vil jeg have, at klubbens oplysninger gemmes og indlæses automatisk, så mine registreringer ikke går tabt, når programmet lukkes.

**Acceptkriterier:**
- Givet at der registreres eller ændres oplysninger, så gemmes oplysningerne i tekstfiler.
- Når programmet startes, indlæses klubbens oplysninger automatisk.
- Givet at programmet lukkes og startes igen, så er tidligere registrerede oplysninger stadig tilgængelige.
- Hvis datafilen mangler, starter programmet med en tom klub.

**Krav:** F14

---

## Beslutninger fra projektbeskrivelsen 🟡 Kan udvides

Følgende regler er fastlagt i projektbeskrivelsen og anvendes i systemet:

- Senior er 18 år eller derover.
- Alderen beregnes ud fra fødselsdatoen.

---

## Frivillige udvidelser 🟡 Status skal afklares

Disse udvidelser er beskrevet i projektbeskrivelsen.

| ID | Udvidelse | Status |
|---|---|---|
| U1 | Formanden kan rette et medlems oplysninger, fx skifte mellem aktiv og passiv, motionist og konkurrencesvømmer, eller ændre discipliner. |  |
| U2 | Formanden kan melde et medlem ud. |  |
| U3 | Kassereren kan starte et nyt kontingentår, så alle står som ikke-betalt igen. |  |
| U4 | Hvert hold har en træner, hvis navn vises på holdoversigten. |  |
| U5 | Top 5 beregnes ud fra den bedste af både trænings- og stævnetider. |  |
| U6 | Formanden kan søge efter et medlem på navn. |  |
| U7 | Medlemslisten kan sorteres efter navn, alder eller medlemsnummer. |  |
| U8 | Brugeren vælger rolle ved opstart og ser kun sin egen menu. |  |
| U9 | Kassereren kan se, hvor meget der er indbetalt indtil nu, og hvor meget der mangler. |  |

