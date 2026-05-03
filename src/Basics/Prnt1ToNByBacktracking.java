package Basics;

public class Prnt1ToNByBacktracking {
    public static void print(int i)
    {
        if(i==0) return;
        print(i-1);
        System.out.println(i);
    }

    static void main() {
        print(5);
    }
}
