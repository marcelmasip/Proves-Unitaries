package PrintableReceipt;

import java.math.BigDecimal;

public interface ReceiptPrinter {
    public void init();
    public void addProduct(String description, int quantity, BigDecimal price);
    public void addTaxes(BigDecimal percent);
    public void print(BigDecimal total);
    public String getOutput();
}
