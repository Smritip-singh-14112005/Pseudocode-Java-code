import java.util.Scanner;
public class ProCubeNum {
    public static void cube(int n){
        System.out.println("cube = "+ n*n*n);
             
    }
      public static void main(String [] args){
      
         Scanner sc = new Scanner(System.in);

         int n = sc.nextInt();
          
         cube(n);
} 
}
/*
  PROCEDURE CubeOfNumber ( n : INTEGER):INTEGER
    PRINT n*n*n
    END PROCEDURE
    CALL Cube(3) */
