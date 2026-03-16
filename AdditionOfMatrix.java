import java.util.Scanner;

public class AdditionOfMatrix {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int x[][] = new int[3][3];
        int y[][] = new int[3][3];
        int z[][] = new int[3][3];

        System.out.println("Enter elements of first matrix:");

        for(int r = 0; r < 3; r++) {
            for(int c = 0; c < 3; c++) {
                x[r][c] = sc.nextInt();
            }
        }

        System.out.println("Enter elements of second matrix:");

        for(int r = 0; r < 3; r++) {
            for(int c = 0; c < 3; c++) {
                y[r][c] = sc.nextInt();
            }
        }

        // Addition of matrices
        for(int r = 0; r < 3; r++) {
            for(int c = 0; c < 3; c++) {
                z[r][c] = x[r][c] + y[r][c];
            }
        }

        System.out.println("Result Matrix:");

        for(int r = 0; r < 3; r++) {
            for(int c = 0; c < 3; c++) {
                System.out.print(z[r][c] + " ");
            }
            System.out.println();
        }

        sc.close();
    }
}
/* 
DECLARE x : ARRAY [3][3] of MATRIX
DECLARE y : ARRAY [3][3] of MATRIX 
DECLARE z : ARRAY [3][3] of MATRIX
   FOR c := 0 TO 2
     FOR r := 0 TO 2
     
     READ x[r][c]
     READ y[r][c]
     
END FOR
  END FOR 
      FOR r := 0 TO 2
      FOR C := 0 TO 2
         z[r][c] = x[r][c] + y[r][c]
    END FOR 
END FOR 
   FOR r := 0 TO 2
      FOR c :- 0 TO 2
       PRINT z[r][c]
    END FOR 
END FOR
*/