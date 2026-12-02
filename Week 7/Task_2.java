class teacher
{
    String name;
    public teacher(String name)
    {
        this.name = name;
    }
}
class department
{
    teacher t;
    public department(teacher t)
    {
        this.t = t;
    }
    void show()
    {
        System.out.println(t.name);
    }
}
public class task2
{
    static void main()
    {
        teacher t1 = new teacher("dawar");
//        System.out.println(t1.name);
        department d1 = new department(t1);
        d1.show();
    }
}