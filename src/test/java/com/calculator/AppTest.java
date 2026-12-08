
package com.calculator;

import static org.junit.Assert.assertEquals;
import org.junit.Test;

public class AppTest {

    Calculator calc = new Calculator();

    @Test
    public void testAddition() {
        assertEquals(8, calc.add(5, 3));
    }

    @Test
    public void testSubtraction() {
        assertEquals(2, calc.subtract(5, 3));
    }
}
