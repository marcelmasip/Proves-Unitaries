package Apocalipsis;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;


public class MultipleCellSameStateTest {

    private Cell cell1;
    private Cell cell2;
    private Cell cell3;

    private RandomGeneratorStub gen;

    @BeforeEach
    public void setup() {
        gen = new RandomGeneratorStub();
        cell1 = new Cell(gen, 1);
        cell2 = new Cell(gen, 1);
        cell3 = new Cell(gen, 1);
    }

    @Test
    void testSusceptible() {
        assertEquals(Cell.State.SUSCEPTIBLE, cell1.getState());
        assertEquals(Cell.State.SUSCEPTIBLE, cell2.getState());
        assertEquals(Cell.State.SUSCEPTIBLE, cell3.getState());

        cell1.step(true);
        cell2.step(true);
        cell3.step(true);

        assertNotEquals(Cell.State.SUSCEPTIBLE, cell1.getState());
        assertNotEquals(Cell.State.SUSCEPTIBLE, cell2.getState());
        assertNotEquals(Cell.State.SUSCEPTIBLE, cell3.getState());

        cell1.step(true);
        cell2.step(true);
        cell3.step(true);
        cell1.step(true);
        cell2.step(true);
        cell3.step(true);

        assertNotEquals(Cell.State.SUSCEPTIBLE, cell1.getState());
        assertNotEquals(Cell.State.SUSCEPTIBLE, cell2.getState());
        assertNotEquals(Cell.State.SUSCEPTIBLE, cell3.getState());

        cell1.step(true);
        cell2.step(true);
        cell3.step(true);

        assertNotEquals(Cell.State.SUSCEPTIBLE, cell1.getState());
        assertNotEquals(Cell.State.SUSCEPTIBLE, cell2.getState());
        assertNotEquals(Cell.State.SUSCEPTIBLE, cell3.getState());
    }

    @Test
    void testInfectedWithNeighbour() {
        gen.PInf = 0.01;
        cell1.step(true);
        cell2.step(true);
        cell3.step(true);

        assertEquals(Cell.State.INFECTED, cell1.getState());
        assertEquals(Cell.State.INFECTED, cell2.getState());
        assertEquals(Cell.State.INFECTED, cell3.getState());

        cell1.step(true);
        cell2.step(true);
        cell3.step(true);

        cell1.step(true);
        cell2.step(true);
        cell3.step(true);

        assertNotEquals(Cell.State.INFECTED, cell1.getState());
        assertNotEquals(Cell.State.INFECTED, cell2.getState());
        assertNotEquals(Cell.State.INFECTED, cell3.getState());
    }

    @Test
    void testInfectedWithChance() {
        gen.PInf = 0.000001;
        cell1.step(false);
        cell2.step(false);
        cell3.step(false);

        assertEquals(Cell.State.INFECTED, cell1.getState());
        assertEquals(Cell.State.INFECTED, cell2.getState());
        assertEquals(Cell.State.INFECTED, cell3.getState());

        cell1.step(true);
        cell2.step(true);
        cell3.step(true);

        cell1.step(true);
        cell2.step(true);
        cell3.step(true);

        assertNotEquals(Cell.State.INFECTED, cell1.getState());
        assertNotEquals(Cell.State.INFECTED, cell2.getState());
        assertNotEquals(Cell.State.INFECTED, cell3.getState());
    }

    @Test
    void testGrows() {
        cell1.step(true);
        cell2.step(true);
        cell3.step(true);

        assertNotEquals(Cell.State.RECOVERED, cell1.getState());
        assertNotEquals(Cell.State.RECOVERED, cell2.getState());
        assertNotEquals(Cell.State.RECOVERED, cell3.getState());

        cell1.step(true);
        cell2.step(true);
        cell3.step(true);

        cell1.step(true);
        cell2.step(true);
        cell3.step(true);

        assertEquals(Cell.State.RECOVERED, cell1.getState());
        assertEquals(Cell.State.RECOVERED, cell2.getState());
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
