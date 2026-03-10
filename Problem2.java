 /*
PSEUDOCODE

START

DECLARE p, q, r

SET q = 30
SET p = 10
SET r = 20

IF r > (r + p) THEN
    q = 1
ELSE
    p = p - 2
    r = r - 2
END IF

IF (r > (q + p)) OR TRUE THEN
    q = 0 XOR 5
ELSE
    p = p + 2
    r = p + 2
END IF

PRINT (p + q + r)

END
*/