public class LibraryBookTest {
    public static void main(String[] args){
        LibraryBook book1 = new LibraryBook("1984","someone",590);
        LibraryBook book2 = new LibraryBook();
        book2.setBookTitle("Story");
        book2.setAuthor("Someone2");
        book2.setPages(-50);

        System.out.println("Book1: ");
        System.out.println("Title: "+ book1.getBookTitle() );
        System.out.println("Author: " + book1.getAuthor());
        System.out.println("Pages: "+book1.getPages());
        System.out.println("Is thick: "+book1.isThick());

        System.out.println("Book2: ");
        System.out.println("Title: "+ book2.getBookTitle() );
        System.out.println("Author: " + book2.getAuthor());
        System.out.println("Pages: "+book2.getPages());
        System.out.println("Is thick: "+book2.isThick());


    }
}
