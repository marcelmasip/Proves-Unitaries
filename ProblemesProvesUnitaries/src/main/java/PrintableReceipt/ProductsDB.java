package PrintableReceipt;

import org.DoesNotExistException;

import java.math.BigDecimal;

public interface ProductsDB {
    BigDecimal getPrice(String ID) throws DoesNotExistException;
    public ProductDTO getProduct(String productID) throws DoesNotExistException;
}
