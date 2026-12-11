package PrintableReceipt;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

public class ReceiptPrinterStub implements ReceiptPrinter{

    public final List<String> calls = new ArrayList<>();

    public void init() { calls.add("init"); }
    public void addProduct(String d, int q, BigDecimal p) { calls.add("product:" + d + ":" + q + ":" + p); }
    public void addTaxes(BigDecimal t) { calls.add("taxes:" + t); }
    public void print(BigDecimal total) { calls.add("print:" + total); }
    public String getOutput() { return String.join("\n", calls); }

}
