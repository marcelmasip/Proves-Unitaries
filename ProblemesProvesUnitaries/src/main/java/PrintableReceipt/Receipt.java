package PrintableReceipt;
import org.DoesNotExistException;
import org.IsClosedException;
import org.IsNotClosedException;

import java.math.BigDecimal;
import java.math.RoundingMode;


public class Receipt {

    private boolean isClosed = false;
    private BigDecimal total = new BigDecimal("0.0");
    private ProductsDB BDProductes;
    private ReceiptPrinter rebut;

    public Receipt(ProductsDB prod, ReceiptPrinter rep){
        this.BDProductes = prod;
        this.rebut = rep;
        rep.init();
    }


    public void addLine(String productID, int numUnits) throws IsClosedException, DoesNotExistException {
        if(isClosed){
            throw new IsClosedException("Rebut tancat");
        }
        if(numUnits < 1){
            throw new IllegalArgumentException("S'ha d'introduir al menys un producte.");
        }
        ProductDTO product = BDProductes.getProduct(productID);
        BigDecimal preu = product.getPrice();
        preu = preu.multiply(new BigDecimal(numUnits));
        total = total.add(preu);
        rebut.addProduct(product.getDescription(), numUnits, product.getPrice());
    }

    public void addTaxes(BigDecimal percent) throws IsClosedException{
        if(isClosed){
            throw new IsClosedException("Rebut tancat");
        }

        BigDecimal IVA = total.multiply(percent).divide(new BigDecimal("100"), 3, RoundingMode.UP);
        total = total.add(IVA);
        rebut.addTaxes(percent);
        isClosed = true;
    }

    public BigDecimal getTotal(){
        return total;
    }

    public void printReceipt() throws DoesNotExistException, IsNotClosedException{
        if(!isClosed){
            throw new IsNotClosedException("El rebut no esta tancat.");
        }
        rebut.print(total);
    }
}

