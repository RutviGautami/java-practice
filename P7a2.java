class Book {
    private String authorName;

    Book(String authorName) {
        this.authorName = authorName;
    }

    public String getAuthorName() {
        return authorName;
    }

    public void display() {
        System.out.println("Author: " + authorName);
    }
}

class BookPublication extends Book {
    private String title;

    BookPublication(String authorName, String title) {
        super(authorName);
        this.title = title;
    }

    @Override
    public void display() {
        System.out.println("Book Publication -> Author: " + getAuthorName() + ", Title: " + title);
    }
}

class PaperPublication extends Book {
    private String title;

    PaperPublication(String authorName, String title) {
        super(authorName);
        this.title = title;
    }

    @Override
    public void display() {
        System.out.println("Paper Publication -> Author: " + getAuthorName() + ", Title: " + title);
    }
}

public class P7a2 {
    public static void main(String[] args) {
        String author = args.length > 0 ? args[0] : "Dr. A. P. J. Abdul Kalam";
        String bookTitle = args.length > 1 ? args[1] : "Wings of Fire";
        String paperTitle = args.length > 2 ? args[2] : "Aerospace Systems Analysis";

        Book ref;
        ref = new BookPublication(author, bookTitle);
        ref.display();

        ref = new PaperPublication(author, paperTitle);
        ref.display();
    }
}
