package Basics;

public class SumOf1ToN_02 {
    public static int sumof1ToN(int n)
    {
        if(n==0)
        {
            return 0;
        }
        return n+sumof1ToN(n-1);
    }

    static void main() {

        System.out.println(sumof1ToN(10));
    }
}

