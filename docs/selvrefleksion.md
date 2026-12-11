# Selvrefleksion af Delfinen projektet

1. **Filer:** Gemmer I medlemmer og resultater i én fil eller flere? Skriver I til filen løbende
   eller kun, når programmet lukker?
- I flere filer, som bliver gemt lige efter de bliver oprettet.
2. **Medlemsnummer:** Hvordan finder programmet det næste nummer? Hvad sker der med nummeret, hvis
   et medlem bliver meldt ud?
- Den søger igennem et for loop og giver det højeste medlemsnummer + 1.
- Tror ikke vi kan slette et medlem..
3. **Alder:** Hvordan regner I alderen ud, og hvorfor gemmer I fødselsdatoen og ikke alderen?
- Det gør vi med localDate, fordi programmet skal kunne vide hvornår man skifter imellem medlemsskabs-kategorier.
4. **Arv:** Har I brugt arv til konkurrencesvømmere? Hvorfor, eller hvorfor ikke?
- Nej, fordi...
5. **Enums:** Hvor har I brugt enum, og hvad havde alternativet været?
- Til Discipliner, medlemsskabstype og svømmetype. Alternativet er at man giver den information ved oprettelse af medlemmerne.
6. **Top 5:** Hvordan finder I de fem hurtigste? Har I brugt `Comparator` eller `Comparable`? Hvilken
   klasse har ansvaret for at lave listen, og hvorfor lige den?
- Vi smider medlemmer ind i et Array, ser om de er i competition kategorien, tjekker om de er på junior eller seniorholdet. Tager deres bedste resultat hvis de har et og udskriver til sidst top 5.
- Der bruges Comparator. 
- TopFiceService, fordi...
7. **Test:** Hvad har I unit-testet, og hvad har I kun testet ved at køre programmet? Hvilke
   grænsetilfælde (fx 18 og 60 år) er dækket?
- Medlemmer, kontingent, konkurrence resultater, vis medlemmer.
- Tests der inbefatter CSV filerne er testet manuelt (om der rent faktisk bliver skrevet til filen og hvornår fx)
- Ingen grænseværdi?...
8. **Git:** Hvordan har I brugt branches? Hvad gik godt, og hvor fik I konflikter? Hvordan ser en
   god commit-besked ud?
- Ved hver ny userstory. I starten gik det godt, men i Sprint 2 var der flere konflikter og code der blev tabt.
- Kunne fx være: "Tilføjet ny test-klasse og tests til US5"
9. **Boardet:** Hvilke kolonner havde I? Var boardet opdateret? Brugte I det til stand-up? Kunne
   I have klaret jer uden?
- No Sprint, Sprint 1, Sprint 2.
- I starten ikke, men til sidst var vi gode til at opdatere boardet. Nej, ingen standup.
10. **Kodekvalitet:** Hvad har I gjort for at holde koden enkel og læsbar? Hvilken del af koden er
    sværest at forstå for en udefra? **Hvad vil I gerne have, at reviewerne ser særligt på?**
- Vi har kommentarer i koden som forklarer lidt.
- Måske FileHandler? Den blev lidt for omfattende.
- Overordnet hvad en runde refactor kunne hjælpe os med, hvor skal der ryddes op.
11. **Læring:** Hvad var det mest lærerige ved projektet, for jer hver især og som gruppe?
- Michael: Koordinering er vigtigt. Det blev hurtigt uoverskueligt, så at sætte sig ind i de andres kode og forstå det og hvordan det skal sættes sammen med din egen kode skal prioriteres.
- Issa: 
- Fatima:
- William: Kommunikation er meget vigtigt i et gruppeprojekt. Når der ikke blev kommunikeret om ændringer eller branches, kunne der hurtigt opstå misforståelser eller problemer. 
- Gruppe: