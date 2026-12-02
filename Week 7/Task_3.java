class room
{
    public room(String name)
    {
        this.name = name;
    }
    void display()
    {
        System.out.println("suvaid");
    }

    String name;
}
class house
{
    room m = new room("dawar");
    void display()
    {
        System.out.println(m.name);
    }
}
public class Task3
{
    static void main()
    {
        house h1 = new house();
        h1.display();

    }
}