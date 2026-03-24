# Refactoring-Ergebnis

Dieses Paket enthält eine vollständig überarbeitete Lösung für die Aufgabe aus dem PDF.

## Inhalt
- `src/refactoring`: finaler Java-Code mit Javadoc
- `docs`: generierte Javadoc-Dokumentation
- `UML_Klassendiagramm.png` und `UML_Klassendiagramm.svg`: UML der finalen Lösung
- `run_output.txt`: Beispielausgabe der `DrawIt`-Klasse

## Wichtige Änderungen
- `Geometry` ist jetzt abstrakt und enthält nur noch gemeinsame Zustände.
- Doppelte Attribute in `Circle`, `Rectangle` und `Square` wurden entfernt.
- `Square` erbt nun sinnvoll von `Rectangle`.
- Dimensionen und Farben werden validiert, statt fehlerhafte Werte nur auszugeben.
- `GeometryCollection` verhindert doppelte IDs innerhalb der Sammlung.
- Der Zugriff per ID läuft über eine `Map`, dadurch bleibt der Code klar und effizient.
- Exceptions wurden in eigene Dateien ausgelagert und korrekt benannt.
- Javadoc wurde ergänzt und erklärt jeweils nicht nur was gemacht wird, sondern auch warum.
