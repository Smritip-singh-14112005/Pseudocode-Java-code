public class Problem3 {
 public static void main(String[] args) {

        int p, q, r;

        p = 1;
        q = 5;
        r = 7;

        r = q + p;

        if ((3 + p) < (q + 3)) {
            if ((r + q + 8) < (q + p + r)) {
                r = (3 + 30) + r;
            }
            r = (q + 1) + q;
        } 
        else {
            if ((r + q) < (p + q)) {
                q = 12 + q;
            } 
            else {
                r = q + p;
            }
            r = (p + q) + r;
        }

        r = r + r;

        System.out.println(p + q + r);
    }
    
}
/* 
DECLARE p, q, r : INTEGER

SET p = 1
SET q = 5
SET r = 7

r = q + p

IF (3 + p) < (q + 3) THEN
    IF (r + q + 8) < (q + p + r) THEN
        r = (3 + 30) + r
    END IF

    r = (q + 1) + q

ELSE
    IF (r + q) < (p + q) THEN
        q = 12 + q
    ELSE
        r = q + p
    END IF

    r = (p + q) + r
END IF

r = r + r

PRINT p + q + r*/