package ForestFireModel;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;


public class SingleCellTest {
    private Cell cell;
    private RandomGeneratorStub gen;

    @BeforeEach
    public void setup(){
        gen = new RandomGeneratorStub();
        cell = new Cell(gen);
    }

    @Test
    void testEmpty(){
        assertEquals(Cell.State.EMPTY, cell.getState());

        cell.step(false);
        assertNotEquals(Cell.State.EMPTY, cell.getState());

        cell.step(true);
        assertNotEquals(Cell.State.EMPTY, cell.getState());

        cell.step(false);
        assertEquals(Cell.State.EMPTY, cell.getState());
    }

    @Test
    void testBurns(){
        cell.step(false);
        gen.PBurn = 0.01;
        cell.step(true);
        assertEquals(Cell.State.BURNING, cell.getState());

        cell.step(false);
        assertNotEquals(Cell.State.BURNING, cell.getState());
        cell.step(false);
        assertNotEquals(Cell.State.BURNING, cell.getState());


        gen.PBurn = 0.00005;
        cell.step(false);
        assertEquals(Cell.State.BURNING, cell.getState());
    }

    @Test
    void testGrows(){
        cell.step(false);
        assertEquals(Cell.State.TREE, cell.getState());

        cell.step(true);
        gen.PGrowth = 1;
        cell.step(false);
        cell.step(false);
        assertNotEquals(Cell.State.TREE, cell.getState());
    }
}
