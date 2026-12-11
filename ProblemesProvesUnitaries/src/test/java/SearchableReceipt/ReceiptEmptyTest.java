package SearchableReceipt;

import org.DoesNotExistException;
import org.IsClosedException;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.*;

public class ReceiptEmptyTest {

    Receipt rebut;
    ProductsDBStub base;

    @BeforeEach
    public void setup(){
        base = new ProductsDBStub();
        rebut = new Receipt(base);
    }

    @Test
    void testIsEmpty(){
        assertEquals(new BigDecimal("0.0"), rebut.getTotal());
        assertThrows(DoesNotExistException.class, () -> base.getPrice("Pa"));
    }

    @Test
    void testAddingOneUnit(){
        assertThrows(DoesNotExistException.class, () -> rebut.addLine("Pa", 1));
        base.addProduct("Pa", new BigDecimal("1.5"));
        assertDoesNotThrow(() -> rebut.addLine("Pa",1));
        assertDoesNotThrow(() -> rebut.addTaxes(new BigDecimal("20")));
        assertThrows(IsClosedException.class, () -> rebut.addLine("Pa",1));
        assertThrows(IsClosedException.class, () -> rebut.addTaxes(new BigDecimal("20")));

    }

    @Test
    void testAddingMultipleUnits(){
        assertThrows(DoesNotExistException.class, () -> rebut.addLine("Pa", 1));
        assertThrows(DoesNotExistException.class, () -> rebut.addLine("Aigua", 3));
        base.addProduct("Pa", new BigDecimal("1.5"));
        assertDoesNotThrow(() -> rebut.addLine("Pa",1));
        assertThrows(DoesNotExistException.class, () -> rebut.addLine("Aigua", 3));
        base.addProduct("Aigua", new BigDecimal("0.5"));
        assertDoesNotThrow(() -> rebut.addLine("Aigua",3));
        assertEquals(new BigDecimal("3.0"), rebut.getTotal());
        rebut.addTaxes(new BigDecimal("20"));
        assertEquals(new BigDecimal("3.600"), rebut.getTotal());
        assertThrows(IsClosedException.class, () -> rebut.addLine("Pa", 1));
        assertThrows(IsClosedException.class, () -> rebut.addLine("Aigua", 3));
        assertThrows(IsClosedException.class, () -> rebut.addTaxes(new BigDecimal("30")));
    }
}
