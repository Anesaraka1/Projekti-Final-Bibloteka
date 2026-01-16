
package Bibloteka;
import java.util.*;

public class Member {
    private String memberId;
    private String name;
    private List<LibraryItem> borrowedItems;

    public Member(String memberId, String name) {
        this.memberId = memberId;
        this.name = name;
        this.borrowedItems = new ArrayList<>();
    }

    public String getMemberId() { return memberId; }
    public String getName() { return name; }
    public void addLoan(LibraryItem item) { borrowedItems.add(item); }
    public void removeLoan(LibraryItem item) { borrowedItems.remove(item); }
}