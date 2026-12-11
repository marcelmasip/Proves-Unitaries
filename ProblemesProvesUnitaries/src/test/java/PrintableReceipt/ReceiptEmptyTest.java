package PrintableReceipt;

import PrintableReceipt.ProductsDBStub;
import PrintableReceipt.Receipt;
import org.DoesNotExistException;
import org.IsClosedException;
import org.IsNotClosedException;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.*;

public class ReceiptEmptyTest {

    Receipt rebut;
    ProductsDBStub base;
    ReceiptPrinterStub print;

    @BeforeEach
    public void setup(){
        base = new ProductsDBStub();
        print = new ReceiptPrinterStub();
        rebut = new Receipt(base, print);
    }

    @Test
    void testIsEmpty(){
        assertEquals(new BigDecimal("0.0"), rebut.getTotal());
        assertThrows(DoesNotExistException.class, () -> base.getPrice("Pa"));
        assertEquals("init", print.getOutput());
    }

    @Test
    void testAddingOneUnit(){
        assertThrows(DoesNotExistException.class, () -> rebut.addLine("Pa", 1));

        base.addProduct("Pa", new BigDecimal("1.5"));
        assertDoesNotThrow(() -> rebut.addLine("Pa",1));
        assertThrows(IsNotClosedException.class, () -> rebut.printReceipt());

        assertDoesNotThrow(() -> rebut.addTaxes(new BigDecimal("20")));

        assertThrows(IsClosedException.class, () -> rebut.addLine("Pa",1));
        assertThrows(IsClosedException.class, () -> rebut.addTaxes(new BigDecimal("20")));
        assertDoesNotThrow(() -> rebut.printReceipt());

        assertEquals("init\n" + "product:null:1:1.5\n" + "taxes:20\n" + "print:1.800", print.getOutput());
    }

    @Test
    void testAddingMultipleUnits(){
        assertThrows(DoesNotExistException.class, () -> rebut.addLine("Pa", 1));
        assertThrows(DoesNotExistException.class, () -> rebut.addLine("Aigua", 3));

        base.addProduct("Pa", new BigDecimal("1.5"));
        assertDoesNotThrow(() -> rebut.addLine("Pa",1));

        assertThrows(IsNotClosedException.class, () -> rebut.printReceipt());
        assertThrows(DoesNotExistException.class, () -> rebut.addLine("Aigua", 3));

        base.addProduct("Aigua", new BigDecimal("0.5"));
        assertDoesNotThrow(() -> rebut.addLine("Aigua",3));
        assertThrows(IsNotClosedException.class, () -> rebut.printReceipt());

        assertEquals(new BigDecimal("3.0"), rebut.getTotal());
        rebut.addTaxes(new BigDecimal("20"));
        assertEquals(new BigDecimal("3.600"), rebut.getTotal());

        assertDoesNotThrow(() -> rebut.printReceipt());
        assertThrows(IsClosedException.class, () -> rebut.addLine("Pa", 1));
        assertThrows(IsClosedException.class, () -> rebut.addLine("Aigua", 3));
        assertThrows(IsClosedException.class, () -> rebut.addTaxes(new BigDecimal("30")));
        assertEquals("init\n" + "product:null:1:1.5\n" + "product:null:3:0.5\n" + "taxes:20\n" + "print:3.600",
                print.getOutput());
    }
}
