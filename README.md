Ytterligare info om inlämningen:

Projektet innehåller ett par ytterligare metoder som jag lade till för att underlätta testning av koden, men de inverkar i övrigt inte alls på projektets funktion. 
Funktionen deleteCall under CustomerDaoJdbcTemplateImpl tar bort ett call utifrån sitt ID. Funktionen purgeCalls under samma klass rensar bort alla calls kopplade till ett visst customer-ID.
Utöver det så finns det en testklass, clientTest, som skapar, tar bort, ändrar och söker på data för att kolla så att alla metoder fungerar.

//David
