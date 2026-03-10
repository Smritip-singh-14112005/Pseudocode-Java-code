public class Problem4 {
    public static void main(String[] args) {

        int p = 4;
        int q = 2;
        int r = 8;

        for(r = 5; r <= 6; r++) {
            p = (r + r) ^ r;   // XOR
            q = (8 + 3) + p;
        }

        for(r = 5; r <= 8; r++) {
            p = 4 + r;
            p = 1 + q;
        }

        System.out.println(p + q);
    } 
}
/* DECLARE p, q, r : INTEGER
SET p = 4
SET q = 2
SET r = 8

FOR r FROM 5 TO 6
    p = (r + r) ^ r
    q = (8 + 3) + p
END FOR

FOR r FROM 5 TO 8
    p = 4 + r
    p = 1 + q
END FOR

PRINT p + q*/