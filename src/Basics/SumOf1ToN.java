package Basics;

public class SumOf1ToN {
    public static void sumof1ToN(int n,int sum)
    {
        if(n==0)
        {
            System.out.println(sum);
            return;
        }
        sumof1ToN(n-1,sum+n);
    }

    static void main() {
        sumof1ToN(5,0);
    }
}

//public class SumOf1ToN {
//    static int sum=0;
//    public static void sumof1ToN(int n)
//    {
//       if(n==0)
//       {
//           System.out.println(sum);
//           return;
//       }
//       sum+=n;
//       sumof1ToN(n-1);
//    }
//
//    static void main() {
//        sumof1ToN(5);
//    }
//}
