package ForestFireModel;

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
        cell1 = new Cell(gen);  //Cell 1 starts burning
        cell2 = new Cell(gen);  //Cell 2 starts empty
        cell3 = new Cell(gen);  //Cell 3 starts with tree

        gen.PGrowth = 0.001;
        gen.PBurn = 0.0004;

        cell1.step(false);
        cell1.step(true);
        cell3.step(false);
    }

    @Test
    void testOneStepAllTrue(){
        cell1.step(true);
        cell2.step(true);
        cell3.step(true);

        assertEquals(Cell.State.EMPTY, cell1.getState());
        assertEquals(Cell.State.TREE, cell2.getState());
        assertEquals(Cell.State.BURNING, cell3.getState());
    }

    @Test
    void testOneStepAllFalse(){
        cell1.step(false);
        cell2.step(false);
        cell3.step(false);

        assertEquals(Cell.State.EMPTY, cell1.getState());
        assertEquals(Cell.State.TREE, cell2.getState());
        assertEquals(Cell.State.TREE, cell3.getState());
    }

    @Test
    void testTwoStepsAllTrue(){
        cell1.step(true);
        cell2.step(true);
        cell3.step(true);

        cell1.step(true);
        cell2.step(true);
        cell3.step(true);

        assertEquals(Cell.State.TREE, cell1.getState());
        assertEquals(Cell.State.BURNING, cell2.getState());
        assertEquals(Cell.State.EMPTY, cell3.getState());
    }

    @Test
    void testTwoStepsAllFalse(){
        cell1.step(false);
        cell2.step(false);
        cell3.step(false);

        cell1.step(false);
        cell2.step(false);
        cell3.step(false);

        assertEquals(Cell.State.TREE, cell1.getState());
        assertEquals(Cell.State.TREE, cell2.getState());
        assertEquals(Cell.State.TREE, cell3.getState());
    }
}
