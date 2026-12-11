package SearchableReceipt;

import org.DoesNotExistException;

import java.math.BigDecimal;
import java.util.HashMap;
import java.util.Map;

public class ProductsDBStub implements ProductsDB{
    Map<String, BigDecimal> BaseDeDades = new HashMap<>();

    @Override
    public BigDecimal getPrice(String ID) throws DoesNotExistException{
        if(BaseDeDades.containsKey(ID)){
            return BaseDeDades.get(ID);
        }
        throw new DoesNotExistException("Producte no trobat a la base de dades.");
    }
    public void addProduct(String id, BigDecimal price) {
        if(price.compareTo(new BigDecimal("0.0")) < 0){
            throw new IllegalArgumentException("Introduir preu major que 0");
        }
        BaseDeDades.put(id, price);
    }
}
