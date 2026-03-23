package wildcards;

import java.util.List;

public class Handler<T> {

	private T value;

	public T getValue() {
		return value;
	}

	public void setValue(T value) {
		this.value = value;
	}

	public Handler(T value) {
		super();
		this.value = value;
	}
	
	
	   public void addItems(List<? super T> list) {
	        list.add(value);
	    }
		
}
