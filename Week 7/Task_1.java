class library
{
        book b;
        public library(book b)
     {
         this.b = b;
     }

        void display()
     {
         System.out.println(b.name);
     }

        void suvaid()
    {
        System.out.println("2026-CYS-50");
    }
}
class book
{
        String name;
        public book(String name)
        {
            this.name = name;

        }
        void display()
        {
            System.out.println("suvad");
        }

}
public class Main
{
      static void main()
      {
            book b1 = new book("Around the world in 80 days");
            library l1 = new library(b1);
            b1.display();
            l1.display();
      }
}