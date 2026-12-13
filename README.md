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
<img width="466" height="976" alt="Rescue Desk #1 Fahrzeugverwaltung" src="https://github.com/user-attachments/assets/91199063-3a4b-43aa-8e71-972e621d8c0b" />
<img width="310" height="719" alt="grafik" src="https://github.com/user-attachments/assets/5f897c26-172a-42dd-be97-678ebc878911" />





