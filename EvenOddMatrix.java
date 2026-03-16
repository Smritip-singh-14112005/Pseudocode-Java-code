//[3][3] Matrix count
   import java.util.Scanner;

public class EvenOddMatrix {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int x[][] = new int[3][3];
        int even = 0;
        int odd = 0;

        System.out.println("Enter 9 elements:");

        for(int r = 0; r < 3; r++) {
            for(int c = 0; c < 3; c++) {
                x[r][c] = sc.nextInt();
            }
        }

        for(int r = 0; r < 3; r++) {
            for(int c = 0; c < 3; c++) {

                if(x[r][c] % 2 == 0) {
                    even++;
                } 
                else {
                    odd++;
                }

            }
        }

        System.out.println("Even numbers = " + even);
        System.out.println("Odd numbers = " + odd);

    }
} 

/* 
DECLARE x : ARRAY [3][3] OF INTEGER
DECLARE Even : INTEGER
DECLARE Odd : INTEGER

SET Even := 0
SET Odd := 0

FOR r := 0 TO 2
   FOR c := 0 TO 2
      READ x[r][c]
   END FOR
END FOR

FOR r := 0 TO 2
   FOR c := 0 TO 2
      IF x[r][c] MOD 2 = 0 THEN
         Even := Even + 1
      ELSE
         Odd := Odd + 1
      END IF
   END FOR
END FOR

PRINT "Even Numbers = ", Even
PRINT "Odd Numbers = ", Odd
 */