package Basics;

public class Example_01 {
    public static void print1()
    {
        System.out.println(1);
        print1();
    }

    static void main() {
        print1();
    }
}

//SINCE THERE IS NO ANY BASE CONDITON SO IT RUNS INFINITLY AND GIVE STOCKOVERFLOWEXCEPTION
