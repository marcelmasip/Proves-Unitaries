package Task_Scheduling;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.*;

public class ParallelTest {

    Parallel task;

    @BeforeEach
    public void setup(){
        task = new Parallel();
    }

    @Test
    void testValuesero(){
        assertEquals(0, task.durationInDays());
        assertEquals(0, BigDecimal.ZERO.compareTo(task.costInEuros()));
    }

    @Test
    void testcorrectMaxValue(){
        task.addSubTask(new Simple(new BigDecimal("10"), 3));
        assertEquals(3, task.durationInDays());
        task.addSubTask(new Simple(new BigDecimal("5.74"), 5));
        assertEquals(5, task.durationInDays());
        task.addSubTask(new Simple(new BigDecimal("98.2"), 12));
        assertEquals(12, task.durationInDays());
        task.addSubTask(new Simple(new BigDecimal("98.2"), 2));
        assertEquals(12, task.durationInDays());
    }

    @Test
    void testCorrectTotalCost(){
        task.addSubTask(new Simple(new BigDecimal("10"), 3));
        assertEquals(new BigDecimal("10.0"), task.costInEuros());
        task.addSubTask(new Simple(new BigDecimal("5.74"), 5));
        assertEquals(new BigDecimal("15.74"), task.costInEuros());
        task.addSubTask(new Simple(new BigDecimal("98.2"), 12));
        assertEquals(new BigDecimal("113.94"), task.costInEuros());
    }
}
