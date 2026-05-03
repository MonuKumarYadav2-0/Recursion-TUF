package Basics;

public class Example_02 {
    private static int count=1;
//    public static void print_1_t0_n(int n)
//    {
//
//        if(count==n+1)
//            return ;
//        System.out.println(count);
//        count++;
//        print_1_t0_n(n);
//    }

//    public static void print_1_t0_n(int n)
//    {
//        System.out.println(count);
//        if(count==n)
//            return ;
//
//        count++;
//        print_1_t0_n(n);
//    }

    public static void print_1_t0_n(int n)
    {
        System.out.println(count);
        if(count==n)
            return ;

        count++;
        print_1_t0_n(n);
    }

    static void main() {
        print_1_t0_n(5);
    }
}
