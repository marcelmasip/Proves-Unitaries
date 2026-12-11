package SearchableReceipt;

import org.DoesNotExistException;

import java.math.BigDecimal;
import java.util.HashMap;
import java.util.Map;

public class ProductsDBReal implements ProductsDB{

    Map<String, BigDecimal> BaseDeDades = new HashMap<>();

    @Override
    public BigDecimal getPrice(String ID) {
        if(BaseDeDades.containsKey(ID)){
            return BaseDeDades.get(ID);
        }
        throw new DoesNotExistException("Producte no trobat a la base de dades.");
    }
}
