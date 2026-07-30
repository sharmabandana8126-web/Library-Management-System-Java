import java.util.Scanner;
import java.util.WeakHashMap;

public class Library {
    Scanner input = new Scanner(System.in);
    Book[] books = new Book[100];
    int count = 0;

    public void menu() {
        while(true) {
            System.out.println("--Library Management System--");
            System.out.println("1 Add Book");
            System.out.println("2 Display Book");
            System.out.println("3 Search Book By Name");
            System.out.println("4 Search Book By ID");
            System.out.println("5 Issue Book");
            System.out.println("6 Return Book");
            System.out.println("7 Display Available Books");
            System.out.println("8 Display Issued Books");
            System.out.println("9 Count Total Books");
            System.out.println("10 Delete Book");
            System.out.println("11 Exit\n");

            System.out.println("Enter your choice");
            int choice = input.nextInt();


            switch (choice) {
                case 1:
                    addBook();
                    break;
                case 2:
                    displayBooks();
                    break;
                case 3:
                    searchBook();
                    break;
                case 4:
                    searchById();
                    break;
                case 5:
                    issueBook();
                    break;
                case 6:
                    returnBook();
                    break;
                case 7:
                    displayAvailableBooks();
                    break;
                case 8:
                    displayIssuedBooks();
                    break;
                case 9:
                    countBooks();
                    break;
                case 10:
                    deleteBook();
                    break;
                case 11:
                    System.out.println("--Thank You--");
                    return;
                default:
                    System.out.print("Invalid choice :");
            }
        }

    }


    public void addBook() {
        System.out.println("Enter Book ID :");
        int book_id = input.nextInt();

        input.nextLine();

        System.out.println("Enter Book Name :");
        String book_name = input.nextLine();

        System.out.println("Enter Author Name :");
        String author_name = input.nextLine();

        System.out.println("Enter Price :");
        int price = input.nextInt();

        books[count] = new Book(book_id, book_name, author_name, price);
        count++;

        System.out.println("--Book Added Successfully--");

    }

    public void displayBooks() {
        if (count == 0) {
            System.out.println("No Books Available");
            return;
        }

        for (int i = 0; i < count; i++) {
            books[i].display();
        }
    }

    public void searchBook() {
        input.nextLine();

        System.out.print("Enter Book Name: ");
        String enter_name = input.nextLine();

        boolean found = false;

        for (int i = 0; i < count; i++) {
            if (books[i].book_name.equalsIgnoreCase(enter_name)) {
                books[i].display();
                found = true;
                break;
            }
        }

        if (!found) {
            System.out.println("Book Not Found");
        }
    }

    public void searchById() {
        System.out.print("Enter Book ID: ");
        int enter_id = input.nextInt();

        boolean found = false;

        for (int i = 0; i < count; i++) {
            if (books[i].book_id == enter_id) {
                books[i].display();
                found = true;
                break;
            }
        }

        if (!found) {
            System.out.println("Book Not Found");
        }
    }

    public void issueBook() {
        System.out.print("Enter Book ID: ");
        int enter_id = input.nextInt();

        boolean found = false;

        for (int i = 0; i < count; i++) {
            if (books[i].book_id == enter_id) {
                found = true;
                if (books[i].issued) {
                    System.out.println("Book Already Issued");
                } else {
                    books[i].issued = true;
                    System.out.println("Book Issued Successfully");
                }
                break;
            }
        }

        if (!found) {
            System.out.println("Book Not Found");
        }
    }

    public void returnBook() {
        System.out.print("Enter Book ID: ");
        int enter_id = input.nextInt();

        boolean found = false;

        for (int i = 0; i < count; i++) {
            if (books[i].book_id == enter_id) {
                found = true;
                if (books[i].issued) {
                    books[i].issued = false;
                    System.out.println("Book Returned Successfully");
                } else {
                    System.out.println("Book Already Available");
                }
                break;
            }
        }

        if (!found) {
            System.out.println("Book Not Found");
        }
    }

    public void displayAvailableBooks() {
        if (count == 0) {
            System.out.println("No Books Available.");
            return;
        }

        boolean found = false;

        for (int i = 0; i < count; i++) {
            if (!books[i].issued) {
                books[i].display();
                found = true;
            }
        }

        if (!found) {
            System.out.println("No Available Books.");
        }
    }

    public void displayIssuedBooks() {
        if (count == 0) {
            System.out.println("No Books Available.");
            return;
        }

        boolean found = false;

        for (int i = 0; i < count; i++) {
            if (books[i].issued) {
                books[i].display();
                found = true;
            }
        }

        if (!found) {
            System.out.println("No Issued Books.");
        }
    }

    public void countBooks() {
        System.out.println("Total Books : " + count);

    }

    public void deleteBook() {
        System.out.println("Enter Book ID to Delete:");
        int id = input.nextInt();

        boolean found = false;

        for (int i = 0; i < count; i++) {
            if (books[i].book_id == id) {
                found = true;
                for (int j = i; j < count - 1; j++) {
                    books[j] = books[j + 1];
                }
                books[count - 1] = null;
                count--;
                System.out.println("Book Deleted Successfully.");
                break;
            }
        }

        if (!found) {
            System.out.println("Book Not Found.");
        }
    }


}

