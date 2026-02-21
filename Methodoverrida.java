class car{
    void run()
    {
        System.out.println("running");
    }
}
class Formula1 extends car{
    void run()
    {
        System.out.println("Formula1 is running");
    }
}
public class Methodoverrida{
     public static void main(String[] args) {
        Formula1 f = new Formula1();
        f.run();
    }
}

