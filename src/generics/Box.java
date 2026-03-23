package generics;

public class Box<T> {

	private T Box;
	
	public T getBox() {
		return Box;
	}

	public void setBox(T box) {
		Box = box;
	}

	public Box(T box) {
		super();
		Box = box;
	}

	public Box<T> set(Box<T> value) {
		return value;
	}
	
	public static void main(String[] args) {
	
		
		Box<Integer> str = new Box<Integer>(1);
		Box<String> strBox = new Box<String>("Kutay");
		System.out.println(str.getBox() + " " + strBox.getBox());
	}

}
