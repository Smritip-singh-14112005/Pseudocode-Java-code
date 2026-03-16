import java.util.Scanner;

public class ProAddNum {

    public static void add(int a, int b){
        System.out.println("Sum = " + (a + b));
    }

    public static void main(String[] args){

        Scanner sc = new Scanner(System.in);

        int x = sc.nextInt();
        int y = sc.nextInt();

        add(x,y);

    }
}  

/*
   PROCEDURE ADD ( a : INTEGER , b : INTEGER):INTEGER
     PRINT a + b
   END PROCEDURE
   CALL ADD (12,3)
 GIVE ME PROGRAMME */
