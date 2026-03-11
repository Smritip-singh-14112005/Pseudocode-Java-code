 import java.util.Scanner;
public class ArrayDeclare {


    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        int[] a = new int[5];

        for(int i = 0; i < 5; i++) {
            System.out.print("Enter number: ");
            a[i] = sc.nextInt();
        }

        System.out.println("Array elements are:");

        for(int i = 0; i < 5; i++) {
            System.out.println(a[i]);
        }

        
    } 
}
/* 
 DECLARE a : ARRAY [0,4] OF INTEGER
    FOR i = 0 TO 4
       READ a(i)
       
    END FOR 
       FOR i : = 0 TO 4
          PRINT a[i]
        END FOR */