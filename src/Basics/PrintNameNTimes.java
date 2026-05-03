package Basics;

public class PrintNameNTimes {
    private static int count=1;
    public static void printName(int n)
    {
        if(n+1==count)
            return;
        System.out.println("Monu Kumar Yadav");
        count++;
        printName(5);
    }

    static void main() {
        printName(5);
    }
}
