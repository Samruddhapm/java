import java.util.*;

class publisher
{
    String publisher;

    publisher(String publisher)
    {
        this.publisher = publisher;
    }
}

class book extends publisher
{
    String title, author;

    book(String publisher, String title, String author)
    {
        super(publisher);
        this.title = title;
        this.author = author;
    }
}

class literature extends book
{
    literature(String p, String t, String a)
    {
        super(p, t, a);
    }

    void display()
    {
        System.out.println("Literature: " + title + ", " + author + ", " + publisher);
    }
}

class fiction extends book
{
    fiction(String p, String t, String a)
    {
        super(p, t, a);
    }

    void display()
    {
        System.out.println("Fiction: " + title + ", " + author + ", " + publisher);
    }
}

public class BookStore
{
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);

        System.out.println("Number of literature books:");
        int n = sc.nextInt();
        sc.nextLine();

        for(int i = 0; i < n; i++)
        {
            System.out.println("Enter Title:");
            String title = sc.nextLine();

            System.out.println("Enter Author:");
            String author = sc.nextLine();

            System.out.println("Enter Publisher:");
            String publisher = sc.nextLine();

            literature l = new literature(publisher, title, author);
            l.display();
        }

        System.out.println("Number of fiction books:");
        int n1 = sc.nextInt();
        sc.nextLine();

        for(int i = 0; i < n1; i++)
        {
            System.out.println("Enter Title:");
            String title = sc.nextLine();

            System.out.println("Enter Author:");
            String author = sc.nextLine();

            System.out.println("Enter Publisher:");
            String publisher = sc.nextLine();

            fiction f = new fiction(publisher, title, author);
            f.display();
        }

        sc.close();
    }
}
