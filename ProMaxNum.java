import java.util.*;

public class ProMaxNum {

    public static void max(int a, int b, int c){

        if (a > b && a > c){
            System.out.println("Max = " + a);
        }
        else if (b > a && b > c){
            System.out.println("Max = " + b);
        }
        else{
            System.out.println("Max = " + c);
        }
    }

    public static void main(String[] args){

        Scanner sc = new Scanner(System.in);

        int a = sc.nextInt();
        int b = sc.nextInt();
        int c = sc.nextInt();

        max(a, b, c);

    }
}
    

/* PROCEDURE max ( a : INTEGER, b : INTEGER, c : INTEGER):INTEGER
   IF a>b AND a>c THEN
     PRINT a
    ELSE IF b>a AND b>c THEN 
      PRINT b
      ELSE 
      PRINT c
      END IF
    END PROCEDURE
    CALL max(3,2,1)*/
