package wildcards;

import java.util.ArrayList;
import java.util.List;

public class Container<T>{

	private List<T> elements = new ArrayList<T>();
	 
	public void addElement(T element) {
	     elements.add(element);
	}
	 
	public List<T> getElements() {
	     return elements;
	}

	public static double sumItems (Container <? extends Number> limit) {
		double sum = 0.0;
		for (Number n : limit.getElements()) {
			if(n != null) sum += n.doubleValue();
		}
		return sum;
	}
	
}
