package genericTypebounds;

import java.util.ArrayList;
import java.util.List;

public class ListBox <T extends Number>{

	private List<T> elements;

	public ListBox() {
		this.elements = new ArrayList<T>();
	}

	public List<T> getElements() {
		return elements;
	}

	public void setElements(List<T> elements) {
		this.elements = elements;
	}


	public void addElement (T element) {
		this.elements.add(element);
	}
	
	
	public double sumElement() {
		double sum = 0;
		for (T e : elements) {
			sum += e.doubleValue();
		}
		return sum;
		
	}
	
}
