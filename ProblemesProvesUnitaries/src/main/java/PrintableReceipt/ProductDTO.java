package PrintableReceipt;

import java.math.BigDecimal;

public class ProductDTO {
    private String productID;
    private String description;
    private BigDecimal price;

    public String getProductID() {
        return productID;
    }
    public String getDescription() {
        return description;
    }
    public BigDecimal getPrice() {
        return price;
    }

    public void setProductID(String productID) {
        this.productID = productID;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public void setPrice(BigDecimal price) {
        this.price = price;
    }
}
