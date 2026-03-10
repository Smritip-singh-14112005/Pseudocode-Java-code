import java.util.Scanner;

public class Percentage {
  
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int cn, cd, pm, dbms, ml;
        double per;

        System.out.print("Enter CN marks: ");
        cn = sc.nextInt();

        System.out.print("Enter CD marks: ");
        cd = sc.nextInt();

        System.out.print("Enter PM marks: ");
        pm = sc.nextInt();

        System.out.print("Enter DBMS marks: ");
        dbms = sc.nextInt();

        System.out.print("Enter ML marks: ");
        ml = sc.nextInt();

        per = (cn + cd + pm + dbms + ml) / 5.0;

        if (per >= 90) {
            System.out.println("A+");
        }
        else if (per >= 80) {
            System.out.println("A");
        }
        else if (per >= 70) {
            System.out.println("B+");
        }
        else if (per >= 60) {
            System.out.println("C+");
        }
        else if (per >= 50) {
            System.out.println("D+");
        }
        else {
            System.out.println("F");
        }sc.close();
    }
}

    

/*DECLARE cn : INTEGER
 DECLARE cd : INTEGER
 DECLARE pm : INTEGER
 DECLARE dbms : INTEGER
 DECLARE ml : INTEGER
 
 READ cn,cd,pm,dbms,ml
 DECLARE per : REAL
 
 per := (cn+cd+pm+dbms+ml)/5
 
 IF per>= 90 THEN
     PRINT "A+"
     
     ELSE IF per >= 80 THEN
       PRINT "A+"
       
       ELSE IF per >= 70 THEN
       PRINT "B+"
       
       ELSE IF per >= 60 THEN
       PRINT "C+"
       
       ELSE IF per >= 50 THEN
       PRINT "D+"
       
       ELSE PRINT "F"
       
       END IF */
