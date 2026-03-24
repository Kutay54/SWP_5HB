package refactoring;

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;

/**
 * Verwaltet eine Sammlung geometrischer Objekte.
 * <p>
 * Im Ausgangscode wurde bei jedem Zugriff linear ueber eine Liste gesucht und
 * doppelte IDs konnten unbemerkt eingefuegt werden. Diese Klasse kombiniert
 * deshalb eine Liste fuer die stabile Einfuegereihenfolge mit einer Map fuer den
 * direkten Zugriff per ID.
 *
 * @param <T> konkreter Geometrietyp
 */
public class GeometryCollection<T extends Geometry> {

    /**
     * Erzeugt eine leere Sammlung.
     */
    public GeometryCollection() {
    }

    private final List<T> elements = new ArrayList<>();
    private final Map<Integer, T> elementsById = new LinkedHashMap<>();

    /**
     * Fuegt ein Objekt hinzu.
     *
     * @param geometry Objekt, das gespeichert werden soll
     * @throws IdException wenn die ID bereits existiert
     * @throws IllegalArgumentException wenn {@code geometry} null ist
     */
    public void add(T geometry) throws IdException {
        T checkedGeometry = Objects.requireNonNull(geometry, "Geometry must not be null.");
        if (elementsById.containsKey(checkedGeometry.getId())) {
            throw new IdException("Id %d already exists in this collection.".formatted(checkedGeometry.getId()));
        }
        elements.add(checkedGeometry);
        elementsById.put(checkedGeometry.getId(), checkedGeometry);
    }

    /**
     * Entfernt ein Objekt aus der Sammlung.
     *
     * @param geometry zu entfernendes Objekt
     * @return {@code true}, wenn ein Element entfernt wurde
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
     * Prueft, ob ein Objekt enthalten ist.
     *
     * @param geometry zu pruefendes Objekt
     * @return {@code true}, wenn das Objekt enthalten ist
     */
    public boolean contains(T geometry) {
        return elements.contains(geometry);
    }

    /**
     * Liefert ein Objekt ueber seine ID.
     *
     * @param id gesuchte ID
     * @return passendes Objekt
     * @throws InvalidAccessException wenn kein Objekt mit dieser ID existiert
     */
    public T getById(int id) throws InvalidAccessException {
        T element = elementsById.get(id);
        if (element == null) {
            throw new InvalidAccessException("No geometry found for id %d.".formatted(id));
        }
        return element;
    }

    /**
     * Liefert alle Elemente in ihrer Einfuegereihenfolge.
     *
     * @return unveraenderliche Sicht auf alle gespeicherten Elemente
     */
    public List<T> getAll() {
        return Collections.unmodifiableList(elements);
    }

    /**
     * Liefert die Anzahl der aktuell enthaltenen Elemente.
     *
     * @return Anzahl der gespeicherten Elemente
     */
    public int size() {
        return elements.size();
    }
}
