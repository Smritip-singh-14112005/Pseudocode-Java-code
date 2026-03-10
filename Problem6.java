public class Problem6 {
     public static void main(String[] args) {

        int a = 7, b = 6, c = 5;

        b = a + b;

        if ((b + c) < (c - b) && (2 < a)) {
            c = 11 + a;
        }

        c = (b + a) + a;

        if ((a & 9) < b) {
            b = (a & a) + c;
        }

        System.out.println(a + b + c);
    }
}

/*

DECLARE a, b, c : INTEGER

SET a = 7
SET b = 6
SET c = 5

b = a + b

IF ((b + c) < (c - b) AND (2 < a)) THEN
    c = 11 + a
END IF

c = (b + a) + a

IF ((a AND 9) < b) THEN
    b = (a AND a) + c
END IF

PRINT a + b + c

*/