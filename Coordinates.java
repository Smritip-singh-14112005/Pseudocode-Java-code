import java.util.Scanner;
 public class Coordinates {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter x coordinate: ");
        int x = sc.nextInt();

        System.out.print("Enter y coordinate: ");
        int y = sc.nextInt();

        if (x > 0 && y > 0) {
            System.out.println("Quadrant I");
        } 
        else if (x < 0 && y > 0) {
            System.out.println("Quadrant II");
        } 
        else if (x < 0 && y < 0) {
            System.out.println("Quadrant III");
        } 
        else if (x > 0 && y < 0) {
            System.out.println("Quadrant IV");
        } 
    }

} 
/*
PSEUDOCODE

START
INPUT x coordinate
INPUT y coordinate

IF x > 0 AND y > 0
    PRINT "Quadrant I"

ELSE IF x < 0 AND y > 0
    PRINT "Quadrant II"

ELSE IF x < 0 AND y < 0
    PRINT "Quadrant III"

ELSE IF x > 0 AND y < 0
    PRINT "Quadrant IV"

END
*/
    

