import java.util.Scanner;

public class LibrarySystem {
    Scanner sc = new Scanner(System.in);
    int bookId, totalBook, avlBook;
    String bookName = "", bookAuthor = "", bookCat = "";
    boolean isBookAdd=false;


    void serachBook()
{
    int id;
    if(isBookAdd)
    {
        System.out.println("Enter book id");
        id=sc.nextInt();
        if(bookId==id)
        {
            viewBook();
        }
        else
        {
         System.out.println("Invalid Book id");
        }
    }
    else
    {
        System.out.println("Go and add Book");
    }
}


    void viewBook() {
        if(isBookAdd)
        {
        System.out.println("Your Book Details");
        System.out.println("Book id :" + bookId);
        System.out.println("Book name " + bookName);
        System.out.println("Book Author :" + bookAuthor);
        System.out.println("Book Categry  " + bookCat);
        System.out.println("Total Book  :" + totalBook);
        System.out.println("AVl Book  " + avlBook);
        }
        else
        {
                 System.out.println("Go and add Book");
        }
    }

    void addBook() {
        System.out.println("Add Book Details");
        System.out.println("Enter Your book Id : ");
        bookId = sc.nextInt();
        System.out.println("Enter Your book Name : ");
        sc.nextLine();
        bookName = sc.nextLine();
        System.out.println("Enter Your book Author : ");
        bookAuthor = sc.nextLine();
        System.out.println("Enter Your book Categry : ");
        bookCat = sc.nextLine();
        System.out.println("Enter Your book Total Copy : ");
        totalBook = sc.nextInt();
        avlBook = totalBook;

        isBookAdd=true;
    }

    void mainMenu() {
        System.out.println("Library Management System");
        System.out.println("1. Add Book");
        System.out.println("2. View Book");
        System.out.println("3. Search Book");
        System.out.println("4. Issue Book");
        System.out.println("5. Return Book");
        System.out.println("6. Delete Book");
        System.out.println("7. Library Report");
        System.out.println("8. Exit");
    }

    public static void main(String[] args) {
        LibrarySystem obj = new LibrarySystem();

        int choice;
        do {
            obj.mainMenu();
            System.out.println("Please Enter Your Choice :");
            choice = obj.sc.nextInt();
            switch (choice) {
                case 1:
                    obj.addBook();
                    break;
                case 2:
                    obj.viewBook();
                    break;
                case 3:
                    obj.serachBook();
                    break;
                case 8:
                    System.out.println("Thank for Using Lib system");
                    break;
                default:
                    break;
            }
        } while (choice != 8);

    }
}