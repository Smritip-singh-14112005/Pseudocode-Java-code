// Array of [3][3] matrix
  import java.util.Scanner;

public class MultidimentionalArray2 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int x[][] = new int[3][3];

        // Input matrix
        for(int r = 0; r < 3; r++) {
            for(int c = 0; c < 3; c++) {
                x[r][c] = sc.nextInt();
            }
        }

        // Print matrix
        for(int r = 0; r < 3; r++) {
            for(int c = 0; c < 3; c++) {
                System.out.print(x[r][c] + " ");
            }
            System.out.println();
        }
    }
}  

/* DECLARE x : ARRAY [3][3] OF INTEGER
DECLARE r : INTEGER
DECLARE c : INTEGER

FOR r := 0 TO 2
    FOR c := 0 TO 2
        READ x[r][c]
    END FOR
END FOR

FOR r := 0 TO 2
    FOR c := 0 TO 2
        PRINT x[r][c]
    END FOR
    PRINT NEWLINE
END FOR*/