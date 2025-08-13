package Books;

import java.util.Scanner;

public class books {

    book theBooks[] = new book[50];
    public static int count;

    Scanner input = new Scanner(System.in);

    //  To compare books
    public int compareBookObjects(book b1, book b2) {

        // If book name matches
        if (b1.getBookName().equalsIgnoreCase(b2.getBookName())) {

            // Printing book exists
            System.out.println("Book of this Name Already Exists.");
            return 0;
        }

        // if book serial matches
        if (b1.getsNo() == b2.getsNo()) {

            // Print book exists
            System.out.println("Book of this Serial No Already Exists.");

            return 0;
        }
        return 1;
    }

    // Method 2
    // To add book
    public void addBook(book b) {

        for (int i = 0; i < count; i++) {

            if (this.compareBookObjects(b, this.theBooks[i])
                    == 0) {
                return;
            }
        }

        if (count < 50) {

            theBooks[count] = b;
            count++;
        } else {

            System.out.println("No Space to Add More Books.");
        }
    }

    // Method 3
    // To search book by serial number
    public void searchBySno() {

        // Display messages
        System.out.println("\t\t\t________________________________________");
        System.out.println("\t\t\t\tSEARCH BY SERIAL NUMBER ");
        System.out.println("\t\t\t________________________________________");
        // Class data members
        int sNo;
        System.out.print("Enter Serial No of Book :");
        sNo = input.nextInt();

        int flag = 0;
        System.out.println("S.No\t\tName\t\tAuthor\t\tAvailable Qty\t\tTotal Qty");

        for (int i = 0; i < count; i++) {
            if (sNo == theBooks[i].getsNo()) {
                System.out.println(
                        theBooks[i].getsNo() + "\t\t"
                        + theBooks[i].getBookName() + "\t\t"
                        + theBooks[i].getAuthorName() + "\t\t"
                        + theBooks[i].getBookQtyCopy() + "\t\t\t"
                        + theBooks[i].getBookQty());
                flag++;
                return;
            }
        }
        if (flag == 0) {
            System.out.println("No Book for Serial No " + sNo + " Found.");
        }
    }

    // Method 4
    // To search author by name
    public void searchByAuthorName() {

        // Display message
        System.out.println("\t\t\t________________________________________");
        System.out.println("\t\t\t\t SEARCH BY AUTHOR'S NAME");
        System.out.println("\t\t\t________________________________________");

        // input.nextLine();
        System.out.print("Enter Author Name :");
        String authorName = input.next();

        int flag = 0;

        System.out.println("S.No\t\tName\t\tAuthor\t\tAvailable Qty\t\tTotal Qty");

        for (int i = 0; i < count; i++) {

            // if author matches any of its book
            if (authorName.equalsIgnoreCase(theBooks[i].getAuthorName())) {

                // Print below corresponding credentials
                System.out.println(
                        theBooks[i].getsNo() + "\t\t"
                        + theBooks[i].getBookName() + "\t\t"
                        + theBooks[i].getAuthorName() + "\t\t"
                        + theBooks[i].getBookQtyCopy() + "\t\t\t"
                        + theBooks[i].getBookQty());
                flag++;
            }
        }

        // Else no book matches for author
        if (flag == 0) {
            System.out.println("No Books of " + authorName + " Found.");
        }
    }

    // Method 5
    // To display all books
    public void showAllBooks() {
        System.out.println("\t\t\t\t_____________________________________");
        System.out.println("\t\t\t\t\t  SHOWING ALL BOOKS");
        System.out.println("\t\t\t\t_____________________________________");
        System.out.println("S.No\t\tName\t\tAuthor\t\tAvailable Qty\t\tTotal Qty");

        for (int i = 0; i < count; i++) {

            System.out.println(
                    theBooks[i].getsNo() + "\t\t"
                    + theBooks[i].getBookName() + "\t\t"
                    + theBooks[i].getAuthorName() + "\t\t"
                    + theBooks[i].getBookQtyCopy() + "\t\t\t"
                    + theBooks[i].getBookQty());
        }
    }

    // Method 6
    // To edit the book
    public void upgradeBookQty() {
        System.out.println("\t\t\t\t________________________________________");
        System.out.println("\t\t\t\t\tUPGRADE QUANTITY OF A BOOK ");
        System.out.println("\t\t\t\t________________________________________");
        System.out.println("Enter Serial No of Book :");

        int sNo = input.nextInt();

        for (int i = 0; i < count; i++) {

            if (sNo == theBooks[i].getsNo()) {

                // Display message
                System.out.println("Enter Number of Books to be Added :");

                int addingQty = input.nextInt();
                theBooks[i].setBookQty(theBooks[i].getBookQty() + addingQty);
                theBooks[i].setBookQtyCopy(theBooks[i].getBookQtyCopy() + addingQty);

                return;
            }
        }
    }

    // Method 7
    // To create menu
    public void dispMenu() {

        // Displaying menu
        System.out.println("***********************************************************");
        System.out.println("***********************************************************");
        System.out.println("Press 1 to Add new Book.");
        System.out.println("Press 0 to Exit Application.");
        System.out.println("Press 2 to Upgrade Quantity of a Book.");
        System.out.println("Press 3 to Search a Book.");
        System.out.println("Press 4 to Show All Books.");
        System.out.println("Press 5 to Register Student.");
        System.out.println("Press 6 to Show All Registered Students.");
        System.out.println("Press 7 to Check Out Book. (issue book)");
        System.out.println("Press 8 to Check In Book. (return book)");
        System.out.println("***********************************************************");
        System.out.println("***********************************************************");
    }

    // Method 8
    // To search the library
    public int isAvailable(int sNo) {

        for (int i = 0; i < count; i++) {
            if (sNo == theBooks[i].getsNo()) {
                if (theBooks[i].getBookQtyCopy() > 0) {

                    System.out.println("Book is Available.");
                    return i;
                }
                System.out.println("Book is Unavailable");
                return -1;
            }
        }

        System.out.println("No Book of Serial Number " + " Available in Library.");
        return -1;
    }

    // Method 9
    // To remove the book from the library
    public book checkOutBook() {

        System.out.println("Enter Serial No of Book to be Checked Out :");
        int sNo = input.nextInt();

        int bookIndex = isAvailable(sNo);

        if (bookIndex != -1) {
            theBooks[bookIndex].setBookQtyCopy(theBooks[bookIndex].getBookQtyCopy() - 1);
            return theBooks[bookIndex];
        }
        return null;
    }

    // Method 10
    // To add the Book to the Library
    public void checkInBook(book b) {
        for (int i = 0; i < count; i++) {
            if (b.equals(theBooks[i])) {
                theBooks[i].setBookQtyCopy(theBooks[i].getBookQtyCopy() + 1);
                return;
            }
        }
    }
}
