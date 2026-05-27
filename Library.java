import java.util.ArrayList;

// ABSTRACTION: abstract class, can't be instantiated directly
abstract class LibraryItem {
    // ENCAPSULATION: private fields
    private int id;
    private String title;
    private boolean issued;

    LibraryItem(int id, String title) {
        this.id = id;
        this.title = title;
    }

    int getId() { return id; }
    String getTitle() { return title; }
    boolean isIssued() { return issued; }
    void issue() { issued = true; }
    void giveBack() { issued = false; }

    // abstract method — every subclass must define it
    abstract void show();
}

// INHERITANCE: Book extends LibraryItem
class Book extends LibraryItem {
    private String author;

    Book(int id, String title, String author) {
        super(id, title);
        this.author = author;
    }

    // POLYMORPHISM: overrides show()
    @Override
    void show() {
        String status = isIssued() ? "Issued" : "Available";
        System.out.println("Book: " + getId() + " | " + getTitle() + " | " + author + " | " + status);
    }
}

// INHERITANCE: Magazine extends LibraryItem
class Magazine extends LibraryItem {
    private int issueNo;

    Magazine(int id, String title, int issueNo) {
        super(id, title);
        this.issueNo = issueNo;
    }

    // POLYMORPHISM: same method name, different behavior
    @Override
    void show() {
        String status = isIssued() ? "Issued" : "Available";
        System.out.println("Magazine: " + getId() + " | " + getTitle() + " | #" + issueNo + " | " + status);
    }
}

public class Library {
    public static void main(String[] args) {
        ArrayList<LibraryItem> items = new ArrayList<>();

        items.add(new Book(1, "Java Basics", "Gosling"));
        items.add(new Book(2, "Clean Code", "Martin"));
        items.add(new Magazine(3, "Tech Today", 42));

        System.out.println("--- All Items ---");
        for (LibraryItem item : items) {
            item.show();   // polymorphism — calls correct show() based on type
        }

        items.get(0).issue();
        items.get(2).issue();

        System.out.println("\n--- After Issuing ---");
        for (LibraryItem item : items) {
            item.show();
        }

        items.get(0).giveBack();

        System.out.println("\n--- After Return ---");
        for (LibraryItem item : items) {
            item.show();
        }
    }
}
