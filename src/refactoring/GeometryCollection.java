package refactoring;

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;

public class GeometryCollection<T extends Geometry> {

    /**
     * Erzeugt eine leere Sammlung.
     */
    public GeometryCollection() {
    }

    private final List<T> elements = new ArrayList<>();
    private final Map<Integer, T> elementsById = new LinkedHashMap<>();

    /**
     * Fügt ein Objekt hinzu.
     */
    public void add(T geometry) throws IdException {
        T checkedGeometry = Objects.requireNonNull(geometry, "Geometry must not be null.");
        if (elementsById.containsKey(checkedGeometry.getId())) {
            throw new IdException("Id " + checkedGeometry.getId() + " already exists in this collection.");
        }
        elements.add(checkedGeometry);
        elementsById.put(checkedGeometry.getId(), checkedGeometry);
    }

    /**
     * Entfernt ein Objekt aus der Sammlung.
     */
    public boolean remove(T geometry) {
        if (geometry == null) {
            return false;
        }
        boolean removed = elements.remove(geometry);
        if (removed) {
            elementsById.remove(geometry.getId());
        }
        return removed;
    }

    /**
     * Prüft, ob ein Objekt enthalten ist.
     */
    public boolean contains(T geometry) {
        return elements.contains(geometry);
    }

    /**
     * Liefert ein Objekt über seine ID.
     */
    public T getById(int id) throws InvalidAccessException {
        T element = elementsById.get(id);
        if (element == null) {
            throw new InvalidAccessException("No geometry found for id " + id + ".");
        }
        return element;
    }

    /**
     * Liefert alle Elemente in ihrer Reihenfolge.
     */
    public List<T> getAll() {
        return Collections.unmodifiableList(elements);
    }

    /**
     * Liefert die Anzahl der aktuell enthaltenen Elemente.
     */
    public int size() {
        return elements.size();
    }
}