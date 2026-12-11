package Apocalipsis;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;


public class MultipleCellDifferentStateTest {
    private Cell cell1;
    private Cell cell2;
    private Cell cell3;

    private RandomGeneratorStub gen;

    @BeforeEach
    public void setup(){
        gen = new RandomGeneratorStub();
        cell1 = new Cell(gen, 1);  //Cell 1 starts infected
        cell2 = new Cell(gen, 1);  //Cell 2 starts susceptible
        cell3 = new Cell(gen, 1);  //Cell 3 starts recovered

        gen.PInf = 0.001;

        cell1.step(true);
        cell3.step(true);
        cell3.step(true);
        cell3.step(true);
        cell3.step(true);
    }

    @Test
    void testOneStepAllTrue(){
        cell1.step(true);
        cell2.step(true);
        cell3.step(true);

        assertEquals(Cell.State.INFECTED, cell1.getState());
        assertEquals(Cell.State.INFECTED, cell2.getState());
        assertEquals(Cell.State.RECOVERED, cell3.getState());
    }

    @Test
    void testOneStepAllFalse(){
        cell1.step(false);
        cell2.step(false);
        cell3.step(false);

        assertEquals(Cell.State.INFECTED, cell1.getState());
        assertEquals(Cell.State.SUSCEPTIBLE, cell2.getState());
        assertEquals(Cell.State.RECOVERED, cell3.getState());
    }

    @Test
    void testTwoStepsAllTrue(){
        cell1.step(true);
        cell2.step(true);
        cell3.step(true);

        cell1.step(true);
        cell2.step(true);
        cell3.step(true);

        assertEquals(Cell.State.RECOVERED, cell1.getState());
        assertEquals(Cell.State.INFECTED, cell2.getState());
        assertEquals(Cell.State.RECOVERED, cell3.getState());
    }

    @Test
    void testTwoStepsAllFalse(){
        cell1.step(false);
        cell2.step(false);
        cell3.step(false);

        cell1.step(false);
        cell2.step(false);
        cell3.step(false);

        assertEquals(Cell.State.RECOVERED, cell1.getState());
        assertEquals(Cell.State.SUSCEPTIBLE, cell2.getState());
        assertEquals(Cell.State.RECOVERED, cell3.getState());
    }

    @Test
    void testNoCure() {
        cell1 = new Cell(gen, 0);
        cell2 = new Cell(gen, 0);
        cell3 = new Cell(gen, 0);

        cell1.step(true);
        cell2.step(true);
        cell3.step(true);

        assertEquals(Cell.State.INFECTED, cell1.getState());
        assertEquals(Cell.State.INFECTED, cell2.getState());
        assertEquals(Cell.State.INFECTED, cell3.getState());

        cell1.step(false);
        cell2.step(false);
        cell3.step(false);
        assertEquals(Cell.State.INFECTED, cell1.getState());
        assertEquals(Cell.State.INFECTED, cell2.getState());
        assertEquals(Cell.State.INFECTED, cell3.getState());
        cell1.step(false);
        cell2.step(false);
        cell3.step(false);
        assertEquals(Cell.State.INFECTED, cell1.getState());
        assertEquals(Cell.State.INFECTED, cell2.getState());
        assertEquals(Cell.State.INFECTED, cell3.getState());
        cell1.step(false);
        cell2.step(false);
        cell3.step(false);
        assertEquals(Cell.State.INFECTED, cell1.getState());
        assertEquals(Cell.State.INFECTED, cell2.getState());
        assertEquals(Cell.State.INFECTED, cell3.getState());
    }
}
