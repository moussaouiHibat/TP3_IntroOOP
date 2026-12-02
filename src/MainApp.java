
public class MainApp {

    public static void main(String[] args) {

        // A. Create book1 via the PARAMETERIZED constructor
        Book book1 = new Book("Clean Code", "Robert C. Martin", 3200.0, 2008, 464);

        // B. Create book2 via the DEFAULT constructor + setters
        Book book2 = new Book();

        book2.setTitle("Effective Java");
        book2.setAuthor("Joshua Bloch");
        book2.setPrice(4500.0);
        book2.setYear(2018);
        book2.setPages(400);
        
        // C. Display both
        System.out.println("=== Book 1 ===");
        book1.displayInfo();

        System.out.println("=== Book 2 ===");
        book2.displayInfo();

        // D. Test VALIDATION -- these should be REJECTED
        System.out.println("\n--- Testing validation ---");

        book1.setPrice(-500.0);
        book1.setYear(1200);
        book1.setTitle("");
        book1.setAuthor(null);
        book1.setPages(0);

        // E. Valid changes should be accepted
        book1.setPrice(2900.0);

        System.out.println("\n=== Book 1 after valid price update ===");
        book1.displayInfo();

        // F. isRecent() behavior
        System.out.println("Is Book 1 recent? " + book1.isRecent());
        System.out.println("Is Book 2 recent? " + book2.isRecent());

        // G. Copy constructor
        Book book3 = new Book(book1);

        book3.setTitle("Clean Code (2nd Edition)");

        System.out.println("\n=== Book 3 (copy of Book 1) ===");
        book3.displayInfo();

        // H. Static counter
        System.out.println("Total books created: " + Book.getBookCount());
        
        // Create book4 using Parameterized Constructor **task02

        Book book4 = new Book("IT", "computer science", 500.0, 2000, 208);

        System.out.println("\n=== Book 4 ===");
        book4.displayInfo();
        

     // Task 03: Full Validation Test

     // Test invalid values
     book4.setPages(0);
     book4.displayInfo();

     book4.setPages(-10);
     book4.displayInfo();

     book4.setYear(2050);
     book4.displayInfo();

     // Test valid values
     book4.setPages(400);
     book4.displayInfo();

     book4.setYear(2010);
     book4.displayInfo();

        

  // Task 4: Test isLongBook()

  System.out.println("Is Book 1 long? " + book1.isLongBook());
  System.out.println("Is Book 2 long? " + book2.isLongBook());
  System.out.println("Is Book 3 long? " + book3.isLongBook());
  System.out.println("Is Book 4 long? " + book4.isLongBook());
  
    }
}
