package Students;

import Books.book;

import java.util.Scanner;

public class student {

    private String studentName;
    private String regNum;

    private book borrowedBooks[] = new book[3];
    private int booksCount = 0;

    Scanner input = new Scanner(System.in);

    public student() {

        System.out.println("Enter Student Name:");
        this.studentName = input.nextLine();

        System.out.println("Enter Registration Number:");
        this.regNum = input.nextLine();
    }

    public String getStudentName() {
        return studentName;
    }

    public void setStudentName(String studentName) {
        this.studentName = studentName;
    }

    public String getRegNum() {
        return regNum;
    }

    public void setRegNum(String regNum) {
        this.regNum = regNum;
    }

    public book[] getBorrowedBooks() {
        return borrowedBooks;
    }

    public void setBorrowedBooks(book[] borrowedBooks) {
        this.borrowedBooks = borrowedBooks;
    }

    public int getBooksCount() {
        return booksCount;
    }

    public void setBooksCount(int booksCount) {
        this.booksCount = booksCount;
    }
}
