package SearchableReceipt;
import org.DoesNotExistException;
import org.IsClosedException;

import java.math.BigDecimal;
import java.math.RoundingMode;


public class Receipt {

    private boolean isClosed = false;
    private BigDecimal rebut = new BigDecimal("0.0");
    private ProductsDB BDProductes;

    public Receipt(ProductsDB prod){
        this.BDProductes = prod;
    }

    public void addLine(String productID, int numUnits) throws IsClosedException, DoesNotExistException {
        if(numUnits < 1){
            throw new IllegalArgumentException("S'ha d'introduir al menys un producte.");
        }
        if(isClosed){
            throw new IsClosedException("Rebut tancat");
        }
        BigDecimal preu = BDProductes.getPrice(productID);
        preu = preu.multiply(new BigDecimal(numUnits));
        rebut = rebut.add(preu);
    }

    public void addTaxes(BigDecimal percent) throws IsClosedException{
        if(isClosed){
            throw new IsClosedException("Rebut tancat");
        }

        BigDecimal IVA = rebut.multiply(percent).divide(new BigDecimal("100"), 3, RoundingMode.UP);
        rebut = rebut.add(IVA);
        isClosed = true;
    }

    public BigDecimal getTotal(){
        return rebut;
    }
}

