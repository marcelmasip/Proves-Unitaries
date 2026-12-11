package PrintableReceipt;

import PrintableReceipt.ProductsDBStub;
import PrintableReceipt.Receipt;
import org.IsClosedException;
import org.IsNotClosedException;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.*;

public class ReceiptFullTest {

    Receipt rebut;
    ProductsDBStub base;
    ReceiptPrinterStub print;

    @BeforeEach
    public void setup(){
        base = new ProductsDBStub();
        print = new ReceiptPrinterStub();
        rebut = new PrintableReceipt.Receipt(base, print);

        base.addProduct("Pa", new BigDecimal("1.5"));
        base.addProduct("Aigua", new BigDecimal("0.1"));

        rebut.addLine("Pa", 5);
        rebut.addLine("Aigua", 2);
    }

    @Test
    void testBeforeClose(){
        assertEquals(new BigDecimal("7.7"), rebut.getTotal());
        assertThrows(IsNotClosedException.class, () -> rebut.printReceipt());

        base.addProduct("Vi", new BigDecimal("12"));
        rebut.addLine("Vi", 2);
        assertEquals(new BigDecimal("31.7"), rebut.getTotal());
        assertThrows(IsNotClosedException.class, () -> rebut.printReceipt());

        base.addProduct("Torró de xocolata", new BigDecimal("2.0"));
        rebut.addLine("Torró de xocolata",6);
        assertEquals(new BigDecimal("43.7"), rebut.getTotal());
        assertThrows(IsNotClosedException.class, () -> rebut.printReceipt());
    }

    @Test
    void testAfterClose(){
        assertDoesNotThrow(() -> rebut.addLine("Pa", 3));
        assertDoesNotThrow(() -> rebut.getTotal());
        assertThrows(IsNotClosedException.class, () -> rebut.printReceipt());
        assertDoesNotThrow(() -> rebut.addTaxes(new BigDecimal("35")));

        assertEquals(new BigDecimal("16.470"), rebut.getTotal());

        assertThrows(IsClosedException.class, () -> rebut.addLine("Pa",3));
        assertThrows(IsClosedException.class, () -> rebut.addTaxes(new BigDecimal("11")));

        assertDoesNotThrow(() -> rebut.getTotal());
    }

    @Test
    void testAddingNegativeValues(){
        assertThrows(IllegalArgumentException.class, () -> base.addProduct("Negatiu", new BigDecimal("-1")));

        assertThrows(IllegalArgumentException.class, () -> rebut.addLine("Pa", -3));
    }
}
