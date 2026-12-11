package Task_Scheduling;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.*;

public class SimpleTest {

    Simple task;

    @Test
    void testZeroEach(){
        task = new Simple(new BigDecimal("0.0"), 0);
        assertEquals(new BigDecimal("0.0"), task.costInEuros());
        assertEquals(0, task.durationInDays());
    }

    @Test
    void testDecimalValues(){
        task = new Simple(new BigDecimal("3.56"), 5);
        assertEquals(new BigDecimal("3.56"), task.costInEuros());
        assertEquals(5, task.durationInDays());
    }

    @Test
    void testNegativeValues(){
        assertThrows(IllegalArgumentException.class, () -> task = new Simple(new BigDecimal("3.0"), -1));
        assertDoesNotThrow(() -> task = new Simple(new BigDecimal("-2"), 3));
    }
}

