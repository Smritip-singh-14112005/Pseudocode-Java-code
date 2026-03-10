import java.util.Scanner;

public class ReverseNumber {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int num;
        int revnum = 0;

        System.out.print("Enter a number: ");
        num = sc.nextInt();

        while(num > 0) {
            revnum = revnum * 10 + (num % 10);
            num = num / 10;
        }

        System.out.println("Reverse Number = " + revnum);
    }
}
/* 
DECLARE num : INTEGER
DECLARE revnum : INTEGER

SET revnum = 0

READ num

WHILE num > 0
    revnum = revnum * 10 + (num % 10)
    num = num / 10
END WHILE

PRINT revnum

*/