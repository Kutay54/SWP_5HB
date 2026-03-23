package generics;

import java.util.ArrayList;
import java.util.List;

public class Library {
	private List<Object> medien = new ArrayList<>();

    public void addMedia(Object m) {
        medien.add(m);
    }

    public Object retrieveLast() {
        if (!medien.isEmpty()) {
        return medien.remove(medien.size() - 1);
    }
    return null;
    }
}
