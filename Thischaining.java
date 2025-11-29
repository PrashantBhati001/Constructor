public class Thischaining {

    int val1;
    int val2;

    Thischaining()
    {
        this(10);
    }
    Thischaining(int a)
    {
        this(a,20);
    }
    Thischaining(int a ,int b)
    {
        val1=a;
        val2=b;
        System.out.println("a: "+a);
        System.out.println("b: "+b);
    }
}
