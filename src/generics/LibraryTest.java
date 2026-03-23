package generics;

public class LibraryTest {
	
	
	public static void main(String[] args) {
		
		Library bib = new Library();
	    bib.addMedia(new Book("Kitap"));
	    bib.addMedia(new Video("Momos tiktok Video"));
	    System.out.println(bib.retrieveLast());
	    System.out.println(bib.retrieveLast());
	    
	    LibraryGenerics<Book> BookBib = new LibraryGenerics<>();
	    BookBib.addMedia(new Book("Gregs Tagebuch"));
	    System.out.println(BookBib.retrieveLast());

	    LibraryGenerics<Newspaper> NewspaperBib = new LibraryGenerics<>();
	    NewspaperBib.addMedia(new Newspaper("ZIB"));
	    System.out.println(NewspaperBib.retrieveLast());
		
	}	
}