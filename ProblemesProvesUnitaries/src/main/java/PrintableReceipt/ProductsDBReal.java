package PrintableReceipt;

import org.DoesNotExistException;

import java.math.BigDecimal;
import java.util.HashMap;
import java.util.Map;

public class ProductsDBReal implements ProductsDB {

    Map<String, ProductDTO> BaseDeDades = new HashMap<>();

    @Override
    public BigDecimal getPrice(String ID) {
        if(BaseDeDades.containsKey(ID)){
            return BaseDeDades.get(ID).getPrice();
        }
        throw new DoesNotExistException("Producte no trobat a la base de dades.");
    }
    public void addProduct(String id, BigDecimal price) {
        BaseDeDades.put(id, new ProductDTO());
        BaseDeDades.get(id).setPrice(price);
    }

    @Override
    public ProductDTO getProduct(String productID) throws DoesNotExistException {
        if(!BaseDeDades.containsKey(productID)){
            throw new DoesNotExistException("Producte no trobat a la base de dades.");
        }
        return BaseDeDades.get(productID);
    }

}
