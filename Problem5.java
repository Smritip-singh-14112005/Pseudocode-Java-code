public class Problem5 {
     public static void main(String[] args) {

        int p = 5, q = 2, r = 5;

        for(r = 5; r <= 6; r++) {

            p = (r + 7) + r;

            if((r + q) > (q - r) || 8 < q) {
                q = (p + r) + q;
                continue;
            }
        }

        System.out.println(p + q);
    }
}
/* START

DECLARE p, q, r : INTEGER

SET p = 5
SET q = 2
SET r = 5

FOR r FROM 5 TO 6

    p = (r + 7) + r

    IF ( (r + q) > (q - r) OR (8 < q) ) THEN
        q = (p + r) + q
        CONTINUE
    END IF

END FOR

PRINT p + q

END*/
