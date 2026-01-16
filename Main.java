package Bibloteka;
import java.util.*;

public class Main {
    private static List<LibraryItem> inventory = new ArrayList<>();
    private static Map<String, Member> members = new HashMap<>();
    private static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        // Shto disa libra fillestarë
        inventory.add(new Book("B01", "Pinoku", "Deitel"));
        inventory.add(new Book("B02", "Kronika ne gure", "Robert Martin"));
        inventory.add(new Book("B03", "Gjenerali i ushtrse se vdekur", "Ismail Kadare"));
        inventory.add(new Book("B04", "Lahuta e Malcis", "Gjergj Fishta"));
        inventory.add(new Book("B05", "Bageti e Bujqesi", "Naim Frasheri"));
        members.put("M01", new Member("M01", "Hana Kraniqi"));
        members.put("M01", new Member("M02", "Anesa Raka"));
        members.put("M01", new Member("M03", "Albena Callaku"));


        while (true) {
            System.out.println("\n--- MENUJA E BIBLIOTEKËS ---");
            System.out.println("1. Shfaq Librat");
            System.out.println("2. Huazo Libër");
            System.out.println("3. Kthe Libër");
            System.out.println("4. Dil");
            System.out.print("Zgjedhja juaj: ");

            try {
                int choice = Integer.parseInt(scanner.nextLine());
                if (choice == 1) {
                    for (LibraryItem item : inventory) item.displayInfo();
                } else if (choice == 2) {
                    huazoLiber();
                } else if (choice == 3) {
                    ktheLiber();
                } else if (choice == 4) {
                    break;
                }
            } catch (Exception e) {
                System.out.println("GABIM: " + e.getMessage());
            }
        }
    }

    private static void huazoLiber() throws LibraryException {
        System.out.print("ID e Anëtarit (M01): "); String mId = scanner.nextLine();
        System.out.print("ID e Librit: "); String bId = scanner.nextLine();

        Member m = members.get(mId);
        if (m == null) throw new LibraryException("Anëtari nuk u gjet!");

        for (LibraryItem item : inventory) {
            if (item.getId().equals(bId)) {
                item.borrowItem(m);
                m.addLoan(item);
                System.out.println("U huazua me sukses!");
                return;
            }
        }
        throw new LibraryException("Libri nuk ekziston!");
    }

    private static void ktheLiber() {
        System.out.print("ID e Librit për kthim: "); String bId = scanner.nextLine();
        for (LibraryItem item : inventory) {
            if (item.getId().equals(bId)) {
                item.returnItem();
                System.out.println("Libri u kthye në sistem.");
                return;
            }
        }
    }
}