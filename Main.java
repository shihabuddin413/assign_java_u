import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

class Book {
    String title;
    String author;
    int quantity;

    public Book(String title, String author, int quantity) {
        this.title = title;
        this.author = author;
        this.quantity = quantity;
    }
}

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // Using HashMap to store books, title = key
        Map<String, Book> library = new HashMap<>();

        int choice;

        while (true) {
            System.out.println("\n------ Library Menu ------");
            System.out.println("1. Add Books");
            System.out.println("2. Borrow Books");
            System.out.println("3. Return Books");
            System.out.println("4. Exit");
            System.out.print("Enter your choice: ");

            // Check invalid input (non-integer)
            if (!sc.hasNextInt()) {
                System.out.println("Invalid input! Please enter a number from 1 to 4.");
                sc.next();
                continue;
            }

            choice = sc.nextInt();
            sc.nextLine(); // consume newline

            switch (choice) {

                case 1:
                    System.out.print("Enter Book Title: ");
                    String title = sc.nextLine();

                    System.out.print("Enter Author Name: ");
                    String author = sc.nextLine();

                    System.out.print("Enter Quantity: ");
                    if (!sc.hasNextInt()) {
                        System.out.println("Invalid quantity!");
                        sc.next();
                        break;
                    }

                    int qty = sc.nextInt();
                    sc.nextLine();

                    if (qty <= 0) {
                        System.out.println("Quantity must be positive!");
                        break;
                    }

                    // If book already exists, update quantity
                    if (library.containsKey(title)) {
                        Book existing = library.get(title);
                        existing.quantity += qty;
                        System.out.println(qty + " copies added. Updated quantity: " + existing.quantity);
                    } else {
                        // Add new book
                        library.put(title, new Book(title, author, qty));
                        System.out.println("New book added successfully!");
                    }
                    break;

                case 2:
                    System.out.print("Enter Book Title to Borrow: ");
                    String borrowTitle = sc.nextLine();

                    if (!library.containsKey(borrowTitle)) {
                        System.out.println("This book does not exist in the library!");
                        break;
                    }

                    System.out.print("Enter number of copies to borrow: ");
                    if (!sc.hasNextInt()) {
                        System.out.println("Invalid quantity!");
                        sc.next();
                        break;
                    }

                    int borrowQty = sc.nextInt();
                    sc.nextLine();

                    if (borrowQty <= 0) {
                        System.out.println("Quantity must be positive!");
                        break;
                    }

                    Book b = library.get(borrowTitle);

                    if (b.quantity >= borrowQty) {
                        b.quantity -= borrowQty;
                        System.out.println("Successfully borrowed " + borrowQty + " copies.");
                    } else {
                        System.out.println("Not enough copies available! Only " + b.quantity + " left.");
                    }
                    break;

                case 3:
                    System.out.print("Enter Book Title to Return: ");
                    String returnTitle = sc.nextLine();

                    if (!library.containsKey(returnTitle)) {
                        System.out.println("This book does not belong to our library!");
                        break;
                    }

                    System.out.print("Enter number of copies to return: ");
                    if (!sc.hasNextInt()) {
                        System.out.println("Invalid quantity!");
                        sc.next();
                        break;
                    }

                    int returnQty = sc.nextInt();
                    sc.nextLine();

                    if (returnQty <= 0) {
                        System.out.println("Quantity must be positive!");
                        break;
                    }

                    Book r = library.get(returnTitle);
                    r.quantity += returnQty;
                    System.out.println("Successfully returned " + returnQty + " copies.");
                    break;

                case 4:
                    System.out.println("Exiting program... Thank you!");
                    sc.close();
                    return;

                default:
                    System.out.println("Invalid choice! Please select between 1–4.");
            }
        }
    }
}

