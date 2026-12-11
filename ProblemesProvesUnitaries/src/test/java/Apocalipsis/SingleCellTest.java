package Apocalipsis;


import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;


public class SingleCellTest {
    private Cell cell;
    private RandomGeneratorStub gen;

    @BeforeEach
    public void setup(){
        gen = new RandomGeneratorStub();
        cell = new Cell(gen, 2);
    }

    @Test
    void testSusceptible(){
        assertEquals(Cell.State.SUSCEPTIBLE, cell.getState());

        cell.step(true);
        assertNotEquals(Cell.State.SUSCEPTIBLE, cell.getState());

        cell.step(false);
        assertNotEquals(Cell.State.SUSCEPTIBLE, cell.getState());

        cell.step(false);
        assertNotEquals(Cell.State.SUSCEPTIBLE, cell.getState());
    }

    @Test
    void testInfectedWithNeighbour(){
        gen.PInf = 0.01;
        cell.step(true);
        assertEquals(Cell.State.INFECTED, cell.getState());

        cell.step(false);
        cell.step(false);
        cell.step(false);
        assertNotEquals(Cell.State.INFECTED, cell.getState());
    }

    @Test
    void testInfectedWithChance(){
        cell.step(true);
        gen.PInf = 0.00005;
        cell.step(false);
        assertEquals(Cell.State.INFECTED, cell.getState());

        cell.step(false);
        cell.step(false);
        cell.step(false);
        assertNotEquals(Cell.State.INFECTED, cell.getState());
    }

    @Test
    void testRecovers(){
        cell.step(true);
        assertNotEquals(Cell.State.RECOVERED, cell.getState());

        cell.step(true);
        cell.step(false);
        cell.step(false);
        assertEquals(Cell.State.RECOVERED, cell.getState());
    }

    @Test
    void testNoCure(){
        cell = new Cell(gen, 0);

        cell.step(true);
        assertEquals(Cell.State.INFECTED, cell.getState());
        cell.step(false);
        assertEquals(Cell.State.INFECTED, cell.getState());
        cell.step(false);
        assertEquals(Cell.State.INFECTED, cell.getState());
        cell.step(false);
        assertEquals(Cell.State.INFECTED, cell.getState());
        cell.step(false);
        assertEquals(Cell.State.INFECTED, cell.getState());
        cell.step(false);
        assertEquals(Cell.State.INFECTED, cell.getState());
    }
}
