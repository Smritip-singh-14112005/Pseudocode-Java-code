

import java.util.Scanner;

public class Palindrome {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int n, num, a, b = 0;

        System.out.print("Enter a number: ");
        num = sc.nextInt();

        n = num;

        while(num > 0) {
            a = num % 10;
            b = b * 10 + a;
            num = num / 10;
        }

        if(n == b) {
            System.out.println("Palindrome");
        }
        else {
            System.out.println("Not Palindrome");
        }
    }
}
/* DECLARE n : INTEGER 
    DECLARE num : INTEGER 
     DECLARE b : INTEGER 
      DECLARE a : INTEGER 
       SET b := 0
       
    READ num 
    SET n := num 
    
     WHILE num>0
        a := num MOD 10
        b := b * 10 + a
        num := num/10
        
        END WHILE 
        
        IF n == b THEN
          PRINT "Palindrome"
          ELSE 
              PRINT "Not Palindrome"
              
              END IF */