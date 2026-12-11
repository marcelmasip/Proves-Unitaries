package Receipt;

import org.IsClosedException;

import java.math.BigDecimal;
import java.math.RoundingMode;


public class Receipt {

    private boolean isClosed = false;
    BigDecimal rebut = new BigDecimal("0.0");

    public void addLine(BigDecimal pricePerCut, int numUnits) throws IsClosedException{
        if(isClosed){
            throw new IsClosedException("Rebut tancat");
        }
        for(int i=0; i<numUnits; i++) {
            rebut = rebut.add(pricePerCut);
        }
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
