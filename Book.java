
package Bibloteka;

public class Book extends LibraryItem {
    private String author;

    public Book(String id, String title, String author) {
        super(id, title);
        this.author = author;
    }

    @Override
    public void displayInfo() {
        System.out.println("[LIBËR] ID: " + getId() + " | Titulli: " + getTitle() + " | Autor: " + author + " | Statusi: " + (isAvailable() ? "I Lirë" : "I Huazuar"));
    }

    @Override
    public void borrowItem(Member member) throws LibraryException {
        if (!isAvailable()) throw new LibraryException("Gabim: Ky libër është tashmë i huazuar!");
        setAvailable(false);
    }

    @Override
    public void returnItem() {
        setAvailable(true);
    }
}