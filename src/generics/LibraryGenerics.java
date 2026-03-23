package generics;

import java.util.ArrayList;
import java.util.List;

public class LibraryGenerics<T> {
	private List<T> medien = new ArrayList<>();

    public void addMedia(T m) {
        medien.add(m);
    }

    public T retrieveLast() {
        if (!medien.isEmpty()) {
        return medien.remove(medien.size() - 1);
    }
    return null;
    }
}

	
