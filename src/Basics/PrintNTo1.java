package Basics;

public class PrintNTo1 {
    public static void print(int n)
    {
        if(n==0) return;
        System.out.println(n);
        n-=1;
        print(n);
    }

    static void main() {
        print(5);
    }
}
