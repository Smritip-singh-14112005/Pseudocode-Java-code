  public class Problem1 {
 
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

        } else {

            if ((r + q) < (p + q)) {
                q = 12 + q;
            } else {
                r = q + p;
            }

            r = (p + q) + r;
        }

        r = r + r;

        System.out.println(p + q + r);
    }
}  /*
PSEUDOCODE

START

SET a = 1
SET b = 5
SET c = 7

c = b + a

IF (3 + a) < (b + 3) THEN
    IF (c + b + 8) < (b + a + c) THEN
        c = 33 + c
    ENDIF

    c = b + 1 + b

ELSE
    IF (c + b) < (a + b) THEN
        b = b + 12
    ELSE
        c = b + a
    ENDIF

    c = a + b + c
ENDIF

c = c + c

PRINT (a + b + c)

END
*/ 

