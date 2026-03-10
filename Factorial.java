import java.util.Scanner;

public class Factorial {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int num;
        int fact = 1;

        System.out.print("Enter a number: ");
        num = sc.nextInt();

        for(int i = num; i >= 1; i--) {
            fact = fact * i;
        }

        System.out.println("Factorial = " + fact);
    }
}
/* 
DECLARE num : INTEGER
DECLARE fact : INTEGER 
 SET fact := 1
    READ num
    for i := num To 1  STEP-1
             fact := fact * i
    END FOR 
    PRINT fact */
