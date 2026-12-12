package Receipt;

import org.IsClosedException;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.*;

public class ReceiptEmptyTest {

    Receipt rebut;

    @BeforeEach
    public void setup(){
        rebut = new Receipt();
    }

    @Test
    void testIsEmpty(){
        assertEquals(new BigDecimal("0.0"), rebut.getTotal());
    }

    @Test
    void testAddingOneUnit(){
        rebut.addLine(new BigDecimal("3"), 1);
        assertEquals(new BigDecimal("3.0"), rebut.getTotal());
        rebut.addTaxes(new BigDecimal("20"));
        assertEquals(new BigDecimal("3.600"), rebut.getTotal());
        assertThrows(IsClosedException.class, () -> rebut.addLine(new BigDecimal("1"), 1));
        assertThrows(IsClosedException.class, () -> rebut.addTaxes(new BigDecimal("30")));
    }

    @Test
    void testAddingMultipleUnits(){
        rebut.addLine(new BigDecimal("3"), 3);
        assertEquals(new BigDecimal("9.0"), rebut.getTotal());
        rebut.addTaxes(new BigDecimal("20"));
        assertEquals(new BigDecimal("10.800"), rebut.getTotal());
        assertThrows(IsClosedException.class, () -> rebut.addLine(new BigDecimal("1"), 3));
        assertThrows(IsClosedException.class, () -> rebut.addTaxes(new BigDecimal("30")));
    }
}
