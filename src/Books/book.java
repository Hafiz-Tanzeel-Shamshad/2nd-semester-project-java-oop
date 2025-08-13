package Books;

import java.util.Scanner;

public class book {

    private int sNo;
    private String bookName;
    private String authorName;
    private int bookQty;
    private int bookQtyCopy;

    Scanner input = new Scanner(System.in);

    public book() {

        System.out.print("Enter Serial No of Book :");
        this.sNo = input.nextInt();
        input.nextLine();

        System.out.print("Enter Book Name :");
        this.bookName = input.nextLine();

        System.out.print("Enter Author Name :");
        this.authorName = input.nextLine();

        System.out.print("Enter Quantity of Books :");
        this.bookQty = input.nextInt();
        bookQtyCopy = this.bookQty;
    }

    public int getsNo() {
        return sNo;
    }

    public void setsNo(int sNo) {
        this.sNo = sNo;
    }

    public String getBookName() {
        return bookName;
    }

    public void setBookName(String bookName) {
        this.bookName = bookName;
    }

    public String getAuthorName() {
        return authorName;
    }

    public void setAuthorName(String authorName) {
        this.authorName = authorName;
    }

    public int getBookQty() {
        return bookQty;
    }

    public void setBookQty(int bookQty) {
        this.bookQty = bookQty;
    }

    public int getBookQtyCopy() {
        return bookQtyCopy;
    }

    public void setBookQtyCopy(int bookQtyCopy) {
        this.bookQtyCopy = bookQtyCopy;
    }
}
