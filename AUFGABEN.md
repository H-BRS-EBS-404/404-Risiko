# Aufgaben Campus-Risiko

| | Name |
|---|---|
| **A** | _Noah Bellinghausen_ |
| **B** | _Justus Hartmann_ |
| **C** | _Philipp Weber_ |

**So benutzt ihr die Datei:** Auf GitHub die Datei öffnen → Stift-Symbol (Bearbeiten).
Fertige Punkte von `- [ ]` auf `- [x]` ändern, in der Übersicht den Status anpassen → „Commit changes“.

**Reihenfolge:** A baut zuerst das Grundgerüst, B und C bauen darauf auf.
Bis dahin können B und C schon die Teile ohne Fenster bauen (B: Würfel und Kampf, C: Karten-Klassen und Tauschregeln).

---

## Übersicht

| Teil | Was programmieren | Wer | Status | Dateien |
|---|---|---|---|---|
| Grundgerüst | Raum | A | Zu tun | `Raum.java` |
| Grundgerüst | Gebäudegruppe und Campus | A | Zu tun | `Gebaeude.java`, `Campus.java` |
| Grundgerüst | Campuskarte aufbauen | A | Zu tun | `CampusFabrik.java`, `campus_hintergrund.png` |
| Grundgerüst | Fachbereich (Spieler) | A | Zu tun | `Fachbereich.java` |
| Grundgerüst | Spielaufbau und Verstärken | A | Zu tun | `Spiel.java`, `Phase.java` |
| Grundgerüst | Fenster mit Karte | A | Zu tun | `Main.java`, `SpielFenster.java`, `KartenPanel.java` |
| Grundgerüst | Observer: Fenster aktualisiert sich | A | Zu tun | `SpielBeobachter.java` |
| Grundgerüst | Tests Grundgerüst | A | Zu tun | `CampusKarteTest.java`, `SpielTest.java` |
| Kampf & Zugablauf | Würfel als Interface | B | fertig (wird weiterhin besser) | `Wuerfel.java`, `ZufallsWuerfel.java`, `FesterWuerfel.java` |
| Kampf & Zugablauf | Kampf auswürfeln | B | fertig (wird weiterhin besser)| `Kampf.java`, `KampfErgebnis.java` |
| Kampf & Zugablauf | Angreifen im Spiel | B | fertig (wird weiterhin besser) | `Spiel.java`, `UngueltigerZugException.java` |
| Kampf & Zugablauf | Nachrücken nach Eroberung | B | Zfertig (wird weiterhin besser) | `Spiel.java`, `SpielFenster.java` |
| Kampf & Zugablauf | Verschieben und Zug beenden | B | fertig (wird weiterhin besser) | `Spiel.java` |
| Kampf & Zugablauf | Buttons im Fenster | B | fertig (wird weiterhin besser) | `SpielFenster.java` |
| Kampf & Zugablauf | Tests Kampf & Zugablauf | B | fertig (wird weiterhin besser) | `KampfTest.java`, `SpielTest.java` |
| Karten & Missionen | Karten-Klassen | C | Zu tun | `Symbol.java`, `Campuskarte.java`, `Kartenstapel.java` |
| Karten & Missionen | Tauschregeln | C | Zu tun | `Kartentausch.java` |
| Karten & Missionen | Karten im Spiel | C | Zu tun | `Spiel.java`, `Fachbereich.java` |
| Karten & Missionen | Tauschfenster | C | Zu tun | `SpielFenster.java` |
| Karten & Missionen | Missionen | C | Zu tun | `Mission.java` + 3 Unterklassen, `CampusFabrik.java` |
| Karten & Missionen | Spielende | C | Zu tun | `Spiel.java` |
| Karten & Missionen | Mission anzeigen und Spielende-Fenster | C | Zu tun | `SpielFenster.java` |
| Karten & Missionen | Tests Karten & Missionen | C | Zu tun | `KartentauschTest.java`, `SpielTest.java` |

Status: **Zu tun** → **In Arbeit** → **Prüfen** (Pull Request offen) → **Fertig**

---

## A – Grundgerüst

### Raum (`Raum.java`)
- [ ] Name, Position, Besitzer, Anzahl Studierende
- [ ] Räume verbinden (`verbindeMit`, `istNachbarVon`)
- [ ] Studierende hinzufügen und entfernen (nie unter 0)

### Gebäudegruppe und Campus (`Gebaeude.java`, `Campus.java`)
- [ ] Gebäude hat Räume und einen Bonus
- [ ] Prüfen, ob ein Fachbereich die ganze Gruppe hält
- [ ] Campus hat 4 Gruppen: alle Räume, Raum finden, Räume zählen

### Campuskarte aufbauen (`CampusFabrik.java`, `campus_hintergrund.png`)
- [ ] 20 Räume mit Position
- [ ] Verbindungen wie auf unserer Karte
- [ ] Hintergrundbild einbinden

### Fachbereich (`Fachbereich.java`)
- [ ] Name und Farbe
- [ ] Ausgeschieden ja/nein
- [ ] (Karten und Mission fügt C später hinzu)

### Spielaufbau und Verstärken (`Spiel.java`, `Phase.java`)
- [ ] Räume zufällig verteilen
- [ ] Start-Studierende verteilen
- [ ] Verstärkung berechnen: Räume ÷ 3, mindestens 3, plus Gebäude-Bonus
- [ ] Studierende in eigene Räume setzen

### Fenster mit Karte (`Main.java`, `SpielFenster.java`, `KartenPanel.java`)
- [ ] Spieleranzahl abfragen
- [ ] Ein Button pro Raum (Name, Anzahl, Farbe)
- [ ] Seitenleiste mit Anzeige und Buttons
- [ ] Übergabe-Fenster beim Spielerwechsel

### Observer (`SpielBeobachter.java`)
- [ ] Interface `SpielBeobachter`
- [ ] Spiel benachrichtigt bei jeder Änderung
- [ ] Fenster zeichnet neu und schreibt ins Spielprotokoll

### Tests Grundgerüst (`CampusKarteTest.java`, `SpielTest.java`)
- [ ] Karte: 20 Räume, alle erreichbar, Verbindungen stimmen
- [ ] Verstärkung mindestens 3
- [ ] Gebäude-Bonus

---

## B – Kampf & Zugablauf

### Würfel als Interface (`Wuerfel.java`, `ZufallsWuerfel.java`, `FesterWuerfel.java`)
- [ x ] Interface `Wuerfel`
- [ x ] `ZufallsWuerfel` fürs Spiel
- [ x ] `FesterWuerfel` für die Tests

### Kampf auswürfeln (`Kampf.java`, `KampfErgebnis.java`)
- [ x ] Bis zu 3 gegen bis zu 2 Würfel
- [ x ] Sortieren, höchster gegen höchsten
- [ x ] Gleichstand: Verteidiger gewinnt
- [ x ] Ergebnis mit Verlusten

### Angreifen im Spiel (`Spiel.java`, `UngueltigerZugException.java`)
- [ x ] Regeln prüfen: eigener Raum, Nachbar, mindestens 2 Studierende
- [ x ] Eigene Exception bei Regelverstoß
- [ x ] Eroberung: Besitzer wechselt, Studierende rücken nach
- [ x ] Blitzangriff

### Nachrücken nach Eroberung (`Spiel.java`, `SpielFenster.java`)
- [ x ] Weitere Studierende nachziehen lassen
- [ x ] Fenster: wie viele sollen nachrücken?
- [ x ] Eroberter Raum ist danach ausgewählt

### Verschieben und Zug beenden (`Spiel.java`)
- [ x ] Angriff beenden
- [ x ] Einmal verschieben ins Nachbargebiet
- [ x ] Zug beenden, nächster Fachbereich, Runden zählen

### Buttons im Fenster (`SpielFenster.java`)
- [ x ] Angreifen, Blitzangriff, Angriff beenden, Verschieben, Zug beenden
- [ x ] Auswahl: eigener Raum gelb, Ziel rot
- [ x ] Fehlermeldungen rot anzeigen

### Tests Kampf & Zugablauf (`KampfTest.java`, `SpielTest.java`)
- [ x ] Gleichstand
- [ x ] Anzahl Würfel
- [ x ] Eroberung und Nachrücken
- [ x ] Verschieben nur zu Nachbarn

---

## C – Karten & Missionen

### Karten-Klassen (`Symbol.java`, `Campuskarte.java`, `Kartenstapel.java`)
- [ ] Enum `Symbol`: Kaffee, Laptop, Skript, Semesterticket
- [ ] Karte mit Raum und Symbol
- [ ] Stapel mischen, ziehen, zurücklegen

### Tauschregeln (`Kartentausch.java`)
- [ ] Wert eines Sets berechnen
- [ ] Bestes Set finden
- [ ] Joker nicht verschwenden

### Karten im Spiel (`Spiel.java`, `Fachbereich.java`)
- [ ] Karte nach einer Eroberung
- [ ] Ausgewählte Karten tauschen
- [ ] Keine Tauschpflicht

### Tauschfenster (`SpielFenster.java`)
- [ ] Button „Karten tauschen“
- [ ] Fenster mit Häkchen für jede Karte

### Missionen (`Mission.java`, `GebaeudeMission.java`, `RaumAnzahlMission.java`, `SchluesselraumMission.java`, `CampusFabrik.java`)
- [ ] Abstrakte Klasse `Mission`
- [ ] 3 Unterklassen
- [ ] Missionen zufällig verteilen

### Spielende (`Spiel.java`)
- [ ] Sieg durch Mission
- [ ] Sieg durch ganzen Campus
- [ ] Ausscheiden (Karten gehen an den Gewinner)
- [ ] Rundenlimit 15

### Mission anzeigen und Spielende-Fenster (`SpielFenster.java`)
- [ ] Button „Meine Karten & Mission“
- [ ] Gewinner-Fenster

### Tests Karten & Missionen (`KartentauschTest.java`, `SpielTest.java`)
- [ ] Tauschwerte
- [ ] Joker
- [ ] Missionen erfüllt
- [ ] Spielende
