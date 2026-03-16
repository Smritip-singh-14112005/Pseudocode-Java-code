import java.util.Scanner;

public class EvenOdd {
   public EvenOdd() {
   }

   public static void main(String[] var0) {
      Scanner var1 = new Scanner(System.in);
      System.out.print("Enter number: ");
      int var2 = var1.nextInt();
      if (var2 % 2 == 0) {
         System.out.println("Even");
      } else {
         System.out.println("Odd");
      }

   }
}
/*
PSEUDOCODE

START
INPUT number n

IF n % 2 == 0
    PRINT "Even"
ELSE
    PRINT "Odd"

END
*/