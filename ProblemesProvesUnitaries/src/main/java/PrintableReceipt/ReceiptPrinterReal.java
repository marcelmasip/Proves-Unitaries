package PrintableReceipt;

import java.math.BigDecimal;

public class ReceiptPrinterReal implements ReceiptPrinter{
    private String receipt;

    public ReceiptPrinterReal(){
        init();
    }

    @Override
    public void init(){
        receipt = "Acme S.A. \n";
    }

    @Override
    public void addProduct(String description, int quantity, BigDecimal price) {
        receipt = receipt.concat(description + "\t" + quantity + "\t" + price.toString() + "\n");
    }

    @Override
    public void addTaxes(BigDecimal percent) {
        receipt = receipt.concat("TAXES \t" + percent.toString() + "%\n");
    }

    @Override
    public void print(BigDecimal total) {
        receipt = receipt.concat("----------\nTOTAL\t" + total.toString());
    }

    @Override
    public String getOutput() {
        return receipt;
    }
}
