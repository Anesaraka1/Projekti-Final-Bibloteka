
package Bibloteka;

public interface Bibloteka {
    void borrowItem(Member member) throws LibraryException;
    void returnItem();
}