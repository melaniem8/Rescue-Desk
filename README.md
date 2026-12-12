# Rescue-Desk
Dieses Projekt enthält eine Übersicht von eingesetzten Rettungsmitteln.

# Start des Projekts
1) Datenbank starten: docker run --name meine-postgres -e POSTGRES_DB=deine_db -e POSTGRES_USER=dein_user -e POSTGRES_PASSWORD=dein_passwort -p 5432:5432 -d postgres
2) Backend starten: Run BackendApplication.java
3) In Ordner /frontend Folgendes ausführen: $ npm run dev

# Info
Aktuell werden Mitarbeiter nicht komplett aus der Datenbank gelöscht, denn nur die isActive Flag wird geändert. Dies dient dazu, dass bereits angelegte Crews nicht gelöscht werden müssen.

# Datenmodell
## Version 1 - Einfache Fahrzeugverwaltung
https://dbdiagram.io/d/Rescue-Desk-%231-Fahrzeugverwaltung-6b17d26af9ccd17002568965
<img width="466" height="944" alt="Rescue Desk #1 Fahrzeugverwaltung" src="https://github.com/user-attachments/assets/8da95b76-e278-439b-81e4-4774a77ada9a" />
<img width="378" height="819" alt="Bildschirmfoto vom 2026-12-09 10-40-04" src="https://github.com/user-attachments/assets/eb810be9-cf99-4c52-9623-b25e9d748276" />



