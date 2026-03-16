  public class ProSimpleIntrest {

    //procedure
    public static void simint (int pa, double roi, double noy){
        double si;

        si = (pa * noy * roi)/100;

         System.out.println("Simple Intrest =" + si);
    }
         public static void main(String[] args){
            simint(1000,9.4,4.5);
         
    }

    
} 
 /* PROCEDURE SimpleIntrest(pa : INTEGER, roi : REAL, noy: REAL)
        DECLARE si : REAL
                 si := (pa*noy*roi)/100
                 PRINT si
        END PROCEDURE
        CALL simint ( 1000,3.4,4.5) */
