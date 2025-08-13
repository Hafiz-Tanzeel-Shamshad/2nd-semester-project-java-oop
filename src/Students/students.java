package Students;

import java.util.Scanner;

import Books.book;
import Books.books;

public class students {

    // Creating objects of Scanner and students class
    Scanner input = new Scanner(System.in);
    student theStudents[] = new student[1000];

    public static int count = 0;

    public void addStudent(student s) {
        for (int i = 0; i < count; i++) {

            if (s.getRegNum().equalsIgnoreCase(theStudents[i].getRegNum())) {

                // Print statement
                System.out.println("Student of Reg Num " + s.getRegNum() + " is Already Registered.");

                return;
            }
        }

        if (count <= 50) {
            theStudents[count] = s;
            count++;
        }
    }

    public void showAllStudents() {

        System.out.println("Student Name \t\t Reg Number");
        for (int i = 0; i < count; i++) {

            System.out.println(theStudents[i].getStudentName() + "\t\t" + theStudents[i].getRegNum());
        }
    }

    public int isStudent() {
        // Display message only
        System.out.print("Enter Registration Number :");

        String regNum = input.next();

        for (int i = 0; i < count; i++) {

            if (theStudents[i].getRegNum().equalsIgnoreCase(regNum)) {
                return i;
            }
        }

        // Print statements
        System.out.println("Student is not Registered.");
        System.out.println("Get Registered First.");

        return -1;
    }

    // To remove the book
    public void checkOutBook(books book) {
        int studentIndex = this.isStudent();

        if (studentIndex != -1) {
            System.out.println("checking out");

            book.showAllBooks();
            book b = book.checkOutBook();

            System.out.println("checking out");
            if (b != null) {

                if (theStudents[studentIndex].getBooksCount()
                        <= 3) {

                    System.out.println("adding book");
                    theStudents[studentIndex].getBorrowedBooks()[theStudents[studentIndex].getBooksCount()]
                            = b;
                    theStudents[studentIndex].setBooksCount(theStudents[studentIndex].getBooksCount() + 1);

                    return;
                } else {

                    System.out.println(
                            "Student Can not Borrow more than 3 Books.");
                    return;
                }
            }
            System.out.println("Book is not Available.");
        }
    }

    // To add the book
    public void checkInBook(books book) {
        int studentIndex = this.isStudent();
        if (studentIndex != -1) {

            // Printing credentials corresponding to student
            System.out.println("S.No\t\t\tBook Name\t\t\tAuthor Name");

            student s = theStudents[studentIndex];

            for (int i = 0; i < s.getBooksCount(); i++) {

                System.out.println(
                        s.getBorrowedBooks()[i].getsNo() + "\t\t\t"
                        + s.getBorrowedBooks()[i].getBookName() + "\t\t\t"
                        + s.getBorrowedBooks()[i].getAuthorName());
            }

            // Display message only
            System.out.print("Enter Serial Number of Book to be Checked In :");

            int sNo = input.nextInt();

            for (int i = 0; i < s.getBooksCount(); i++) {
                if (sNo == s.getBorrowedBooks()[i].getsNo()) {
                    book.checkInBook(s.getBorrowedBooks()[i]);
                    s.getBorrowedBooks()[i] = null;

                    return;
                }
            }

            System.out.println("Book of Serial No " + sNo + "not Found");
        }
    }
}
