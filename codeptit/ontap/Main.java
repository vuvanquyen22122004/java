import java.util.*;
class Document{
    private List<String> authors;
    private Date date;
    public Document(Date date) {
        this.authors = new ArrayList<>(); this.date = date;
    }
    public String[] getAuthors() {
        return authors.toArray(new String[0]);
    }
    public Date getDate() {
        return date;
    }
    public void addAuthor(String name) {
        authors.add(name);
    }
}
class Book extends Document{
    private String title;
    public Book(String title, Date date) {
        super(date);
        this.title = title;
    }
    public String getTitle() {
        return title;
    }
}
class EMail extends Document {
    private String subject;
    private List<String> to;
    public EMail(String subject, Date date) {
        super(date);
        this.subject = subject;
        this.to = new ArrayList<>();
    }
    public String getSubject() {
        return subject;
    }
    public String[] getTo() {
        return to.toArray(new String[0]);
    }
    public void addRecipient(String recipient) {
        to.add(recipient);
    }
}
public class abc {
    public static void main(String[] args) {
        Book book = new Book("Java Programming", new Date());
        book.addAuthor("Nguyen Van A");
        book.addAuthor("Tran Thi B");
        System.out.println("Book title: " + book.getTitle());
        System.out.println("Authors:");
        for (String author : book.getAuthors()) {
            System.out.println(" - " + author);
        }
        System.out.println("Date: " + book.getDate());
        System.out.println();
        EMail email = new EMail("Meeting Reminder", new Date());
        email.addAuthor("Admin");
        email.addRecipient("user1@example.com");
        email.addRecipient("user2@example.com");
        System.out.println("Email subject: " + email.getSubject());
        System.out.println("From: " + String.join(", ", email.getAuthors()));
        System.out.println("To:");
        for (String recipient : email.getTo()) {
            System.out.println(" - " + recipient);
        }
        System.out.println("Date: " + email.getDate());
    }
}