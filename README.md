# Transaction Data Analyzer 

Ein leichtgewichtiges Java-CLI-Tool, um massive CSV-Transaktionsdaten in Sekundenschnelle zu analysieren.

Gebaut komplett ohne dicke Frameworks (kein Spring, keine externe Datenbank), nur mit den Bordmitteln von Java SE, um ein tiefes Verständnis für Objektorientierung, Datenstrukturen und Performance zu demonstrieren.

##  Das Problem & Die Lösung

**Das Szenario:** Das veraltete Hauptsystem eines Unternehmens exportiert jede Nacht eine unübersichtliche `.csv`-Datei mit hunderttausenden Transaktionen. Das Management braucht morgens sofort Kernzahlen: Wie viel Gesamtumsatz? Wie viele einzigartige Kunden? Gab es Auffälligkeiten?

**Die Lösung:** Dieser Analyzer liest die Datei dynamisch ein, lädt die Daten in den Arbeitsspeicher (In-Memory) und jagt sie durch die Java Streams API. Das Ergebnis ist ein sauber formatierter Tagesbericht direkt im Terminal, also rasend schnell und ressourcenschonend.

##  Features

* **Blitzschnelles In-Memory-Processing:** Keine Datenbank-Bottlenecks. Die Daten werden effizient über das Java Collections Framework im RAM verarbeitet.
* **Fehlertolerant (Resilient):** Kaputte Dateipfade oder fehlerhafte Zeilen bringen das Programm nicht zum Absturz, sondern werden durch sauberes Exception Handling sicher abgefangen.
* **Erweiterbare Architektur:** Dank Interfaces (z.B. `DataReader`) kann das Programm in Zukunft problemlos erweitert werden, um neben CSVs auch XML- oder JSON-Dateien zu lesen.
* **CLI-Reporting:** Direkte, übersichtliche Ausgabe der KPIs im Terminal.

##  Tech Stack & Konzepte unter der Haube

Mir war wichtig, bei diesem Projekt sauberen, wartbaren Code (Clean Code) nach den SOLID-Prinzipien zu schreiben.

* **Sprache:** Java SE (Java 25)
* **Build-Tool:** Maven
* **Testing:** JUnit 5 (für die mathematische Geschäftslogik)
* **Angewandte Kernkonzepte:**
    * **OOP:** Strikte Kapselung und Abstraktion (Single Responsibility).
    * **Collections:** Gezielter Einsatz von `List` (Datenspeicherung) und `Set` (Herausfiltern von Duplikaten).
    * **Modern Java:** Deklarative Datenverarbeitung mit der **Streams API** und Lambdas anstelle von verschachtelten for-Schleifen.

