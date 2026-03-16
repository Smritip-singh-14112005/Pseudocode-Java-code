 // 2D matrix of Array
 import java.util.Scanner;
public class MultidimentionalArray {
   public static void main(String[] args) {
       Scanner sc = new Scanner(System.in);
        
       int x[][] = new int[2][2];

        for(int r = 0; r < 2; r++) {
            for(int c = 0; c < 2; c++) {
                x[r][c] = sc.nextInt();
            }
        }

        for(int r = 0; r < 2; r++) {
            for(int c = 0; c < 2; c++) {
                System.out.print(x[r][c] + " ");
            }
            System.out.println();
        }
    }

   } 

/* DECLARE x : ARRAY [2][2] OF INTEGER
DECLARE r : INTEGER
DECLARE c : INTEGER

FOR r := 0 TO 1
    FOR c := 0 TO 1
        READ x[r][c]
    END FOR
END FOR

FOR r := 0 TO 1
    FOR c := 0 TO 1
        PRINT x[r][c]
    END FOR
    PRINT NEWLINE
END FOR */