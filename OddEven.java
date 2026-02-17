import java.util.*;

public class OddEven {
    static Scanner s = new Scanner(System.in);

    public static void main(String King[]) {
        int arrN[];

        int ct = 0;
        int ect = 0;
        int oct = 0;
        System.out.print("How many number: ");
        ct = s.nextInt();
        arrN = new int[ct];
        int i=1;

        do {
            System.out.print("Enter an integer number: ");
            int N = s.nextInt();
            arrN[i-1] = N;
        /*if (checkEven(N)) 
            System.out.println("You entered even Number.");
        else
            System.out.println("You entered odd Number.");*/
        System.out.println("You entered " + chEvenOdd(N)+ " Number.");
        i++; 
        }
        
        while (i<=ct);
        for (int x = 0; x<arrN.length; ++x) {
             if (arrN[x]%2==0) ++ect; else ++oct;  
        }
        System.out.println("Total number of Even: " + ect);
        System.out.println("Total number of Odd: " + oct);
} 

   /* static boolean checkEven(int N) {
        if (N%2 == 0)
            return true;
        else
            return false;
    }*/

    static String chEvenOdd(int x) {
        if (x%2==0)        
            return "Even";
        else
            return "Odd";
    }
}


