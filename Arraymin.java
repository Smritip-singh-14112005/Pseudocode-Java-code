
  import java.util.Scanner;

public class Arraymin {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int a[] = new int[5];

        for(int i = 0; i < 5; i++) {
            a[i] = sc.nextInt();
        }

        int min = a[0];

        for(int i = 0; i < 5; i++) {
            if(a[i] < min) {
                min = a[i];
            }
        }

        System.out.println("Minimum element is: " + min);
    }
}  

/*DECLARE a : ARRAY[5] OF INTEGER
DECLARE min : INTEGER
DECLARE i : INTEGER

FOR i := 0 TO 4
    READ a[i]
END FOR

SET min := a[0]

FOR i := 0 TO 4
    IF a[i] < min THEN
        SET min := a[i]
    END IF
END FOR

PRINT min*/
 