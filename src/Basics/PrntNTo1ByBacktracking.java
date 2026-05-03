package Basics;

public class PrntNTo1ByBacktracking {
    public static void print(int i,int n)
    {
        if(i==n+1) return;
        print(i+1,n);
        System.out.println(i);
    }

    static void main() {
        print(1,5);
    }
}
