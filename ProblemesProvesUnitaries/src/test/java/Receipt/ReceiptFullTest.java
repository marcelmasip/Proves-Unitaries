package Receipt;

import org.IsClosedException;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import static org.junit.jupiter.api.Assertions.*;

public class ReceiptFullTest {

    Receipt rebut;

    @BeforeEach
    public void setup(){
        rebut = new Receipt();
        rebut.addLine(new BigDecimal("4.0"), 2);
        rebut.addLine(new BigDecimal("6.51"), 3);
    }

    @Test
    void testBeforeClose(){
        assertEquals(new BigDecimal("27.53"), rebut.getTotal());
        rebut.addLine(new BigDecimal("2.376"), 2);
        assertEquals(new BigDecimal("32.282"), rebut.getTotal());
        rebut.addLine(new BigDecimal("5.5"),6);
        assertEquals(new BigDecimal("65.282"), rebut.getTotal());
    }

    @Test
    void testAfterClose(){
        assertDoesNotThrow(() -> rebut.addLine(new BigDecimal("1"), 3));
        assertDoesNotThrow(() -> rebut.getTotal());
        assertDoesNotThrow(() -> rebut.addTaxes(new BigDecimal("35")));
        assertEquals(new BigDecimal("41.216"), rebut.getTotal());
        assertThrows(IsClosedException.class, () -> rebut.addLine(new BigDecimal("1"),3));
        assertThrows(IsClosedException.class, () -> rebut.addTaxes(new BigDecimal("11")));
        assertDoesNotThrow(() -> rebut.getTotal());
    }

    @Test
    void testAddingNegativeValues(){
        assertDoesNotThrow(() -> rebut.addLine(new BigDecimal("-1"), 3));
        assertEquals(new BigDecimal("24.53"), rebut.getTotal());
        assertDoesNotThrow(() -> rebut.addLine(new BigDecimal("1"), -3));
        assertEquals(new BigDecimal("24.53"), rebut.getTotal());
    }
}
