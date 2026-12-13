package junitdemo;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class FactorialTest {


    @Test
    public void testFactorialOfNeg25() {
        assertThrows(IllegalArgumentException.class, () -> Factorial.factorial(-25));
    }

    @Test
    public void testFactorialOf5() {
        assertEquals(120, Factorial.factorial(5));
    }

    @Test
    public void testFactorialOf123() {
        assertThrows(IllegalArgumentException.class, () -> Factorial.factorial(123));
    }

    @Test
    public void testFactorialOf0() {
        assertEquals(1, Factorial.factorial(0));
    }

    @Test
    public void testFactorialOf12() {
        assertEquals(479001600, Factorial.factorial(12));
    }

    @Test
    public void testFactorialOfNeg1() {
        assertThrows(IllegalArgumentException.class, () -> Factorial.factorial(-1));
    }

    @Test
    public void testFactorialOf1() {
        assertEquals(1, Factorial.factorial(1));
    }

    @Test
    public void testFactorialOf11() {
        assertEquals(39916800, Factorial.factorial(11));
    }

    @Test
    public void testFactorialOf13() {
        assertThrows(IllegalArgumentException.class, () -> Factorial.factorial(13));
    }

}