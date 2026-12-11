package ForestFireModel;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;


public class MultipleCellSameStateTest {

    private Cell cell1;
    private Cell cell2;
    private Cell cell3;

    private RandomGeneratorStub gen;

    @BeforeEach
    public void setup(){
        gen = new RandomGeneratorStub();
        cell1 = new Cell(gen);
        cell2 = new Cell(gen);
        cell3 = new Cell(gen);
    }

    @Test
    void testEmpty(){
        assertEquals(Cell.State.EMPTY, cell1.getState());
        assertEquals(Cell.State.EMPTY, cell2.getState());
        assertEquals(Cell.State.EMPTY, cell3.getState());

        cell1.step(false);
        cell2.step(false);
        cell3.step(false);

        assertNotEquals(Cell.State.EMPTY, cell1.getState());
        assertNotEquals(Cell.State.EMPTY, cell2.getState());
        assertNotEquals(Cell.State.EMPTY, cell3.getState());

        cell1.step(true);
        cell2.step(true);
        cell3.step(true);

        assertNotEquals(Cell.State.EMPTY, cell1.getState());
        assertNotEquals(Cell.State.EMPTY, cell2.getState());
        assertNotEquals(Cell.State.EMPTY, cell3.getState());

        cell1.step(true);
        cell2.step(true);
        cell3.step(true);

        assertEquals(Cell.State.EMPTY, cell1.getState());
        assertEquals(Cell.State.EMPTY, cell2.getState());
        assertEquals(Cell.State.EMPTY, cell3.getState());
    }

    @Test
    void testBurns(){
        gen.PBurn = 0.01;
        cell1.step(true);
        cell2.step(true);
        cell3.step(true);

        cell1.step(true);
        cell2.step(true);
        cell3.step(true);

        assertEquals(Cell.State.BURNING, cell1.getState());
        assertEquals(Cell.State.BURNING, cell2.getState());
        assertEquals(Cell.State.BURNING, cell3.getState());

        cell1.step(true);
        cell2.step(true);
        cell3.step(true);

        cell1.step(true);
        cell2.step(true);
        cell3.step(true);

        gen.PBurn = 0.000001;
        cell1.step(false);
        cell2.step(false);
        cell3.step(false);

        assertEquals(Cell.State.BURNING, cell1.getState());
        assertEquals(Cell.State.BURNING, cell2.getState());
        assertEquals(Cell.State.BURNING, cell3.getState());
    }

    @Test
    void testGrows(){
        cell1.step(true);
        cell2.step(true);
        cell3.step(true);

        assertEquals(Cell.State.TREE, cell1.getState());
        assertEquals(Cell.State.TREE, cell2.getState());
        assertEquals(Cell.State.TREE, cell3.getState());

        cell1.step(true);
        cell2.step(true);
        cell3.step(true);

        cell1.step(true);
        cell2.step(true);
        cell3.step(true);

        gen.PGrowth = 1;
        cell1.step(true);
        cell2.step(true);
        cell3.step(true);

        assertNotEquals(Cell.State.TREE, cell1.getState());
        assertNotEquals(Cell.State.TREE, cell2.getState());
        assertNotEquals(Cell.State.TREE, cell3.getState());
    }
}
