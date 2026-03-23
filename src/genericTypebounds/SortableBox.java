package genericTypebounds;
 
public class SortableBox<T extends Comparable<T>> {
	
	private final T content;
	
	
 
	public SortableBox(T content) {
		this.content = content;
		
	}
 
 
	public T getContent() {
		return content;
	}
 
	
	public int compateToOtherBox(SortableBox<T> sb) {
		return(this.content.compareTo(sb.getContent()));
	}
 
	public static void main(String[] args) {
		
		SortableBox<Integer> sb1 = new SortableBox<Integer>(2);
		SortableBox<Integer> sb2 = new SortableBox<Integer>(8);
		System.out.println(sb1.compateToOtherBox(sb2));
		
		SortableBox<String> sb3 = new SortableBox<String>("Kutay");
		SortableBox<String> sb4 = new SortableBox<String>("Tuzcu");
		
		System.out.println(sb3.compateToOtherBox(sb4));
		
		
 
	}
 
}
 