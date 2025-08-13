package Library;

import java.time.LocalDate;

import Books.book;
import Books.books;
import Students.student;
import Students.students;

import java.util.Scanner;

public class Library_Management_Sysytem {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);
        LocalDate date = LocalDate.now();
        System.out.println("Date :" + date);

        System.out.println("\t\t\t\t__________________________________________________________________");
        System.out.println("\t\t\t\t\t Welcome to the Library Management System");
        System.out.println("\t\t\t\t__________________________________________________________________");

        books ob = new books();

        students obStudent = new students();

        int choice = 0;
        int searchChoice;
        String error_handler = "";
        do {
            try {
                ob.dispMenu();
                System.out.print(" Select From The Following Options :");
                choice = input.nextInt();

            } catch (Exception e) {
                System.out.println("Please Enter Integer Number !");
                System.out.println("Try Again");
                error_handler = input.next();
                ob.dispMenu();
                System.out.print(" Select From The Following Options :");
                choice = input.nextInt();
            }
            switch (choice) {

                case 1:
                    book b = new book();
                    ob.addBook(b);
                    break;

                case 2:
                    ob.upgradeBookQty();
                    break;

                case 3:

                    System.out.println(" Press 1 to Search with Book Serial No.");
                    System.out.println(" Press 2 to Search with Book's Author Name.");
                    System.out.print("Select Choice :");
                    searchChoice = input.nextInt();

                    switch (searchChoice) {

                        case 1:
                            ob.searchBySno();
                            break;

                        case 2:
                            ob.searchByAuthorName();
                    }
                    break;

                case 4:
                    ob.showAllBooks();
                    break;

                case 5:
                    student s = new student();
                    obStudent.addStudent(s);
                    break;

                case 6:
                    System.out.println("\t\t\t _________________________________________");
                    System.out.println("\t\t\t\t Show All Registerd Students");
                    System.out.println("\t\t\t _________________________________________");
                    obStudent.showAllStudents();
                    break;

                case 7:
                    obStudent.checkOutBook(ob);
                    System.out.println("______________________________________");
                    System.out.println("\nThe book is Successfully issued! ");
                    System.out.println("______________________________________");
                    break;

                case 8:
                    obStudent.checkInBook(ob);
                    System.out.println("_________________________");
                    System.out.println("\n Return Successfully...");
                    System.out.println("_________________________");
                    break;

                default:

                    System.out.println("ENTER BETWEEN 0 TO 8.");
            }

        } while (choice != 0);
    }
}
