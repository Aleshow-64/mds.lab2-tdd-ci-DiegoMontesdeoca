package calculator;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class StringCalculatorTest {
    
    private final StringCalculator calculator = new StringCalculator();
    
    @Test
    public void testEmptyString() {
        assertEquals(0, calculator.add(""));
    }
    
    @Test
    public void testSingleNumber() {  
        assertEquals(1, calculator.add("1"));
        assertEquals(5, calculator.add("5"));
    }
    
    @Test
    public void testTwoNumbers() {
        assertEquals(3, calculator.add("1,2"));
        assertEquals(10, calculator.add("4,6"));
    }
    
    @Test
    public void testMultipleNumbers() {
        assertEquals(6, calculator.add("1,2,3"));
        assertEquals(15, calculator.add("1,2,3,4,5"));
    }
    
    @Test
    public void testNewLineAsDelimiter() {
        assertEquals(6, calculator.add("1\n2,3"));
    }
    
    @Test
    public void testCustomDelimiter() {
        assertEquals(3, calculator.add("//;\n1;2"));
        assertEquals(6, calculator.add("//|\n1|2|3"));
    }
    
    @Test
    public void testNegativeNumbers() {
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            calculator.add("1,-2,3,-4");
        });
        assertTrue(exception.getMessage().contains("Números negativos no permitidos: -2, -4"));
    }
    
    @Test
    public void testNullInput() {
        assertEquals(0, calculator.add(null));
    }
}