public class Product {

    private String productName = "";
    private int productCode = 9999;
    private double unitCost = 0;
    private boolean inCurrentProductLine = false;

    public Product(String productName, int productCode, double unitCost, boolean inCurrentProductLine) {
        if (productName.length() <= 20)
            this.productName = productName;
        else
            this.productName = productName.substring(0, 20);
        setProductCode(productCode);
        setUnitCost(unitCost);
        this.inCurrentProductLine = inCurrentProductLine;
    }


    public String getProductName(String productName) {
        return productName;
    }

    public int getProductCode(int productCode) {
        return productCode;
    }

    public double getUnitCost(double unitCost) {
        return unitCost;
    }

    public boolean isInCurrentProductLine() {
        return inCurrentProductLine;
    }

    public void setProductName(String productName) {
        if (productName.length() <= 20)
            this.productName = productName;
    }

    public void setProductCode(int productCode) {
        if ((productCode >= 1000) && (productCode <= 9999))
            this.productCode = productCode;
    }

    public void setUnitCost(double unitCost) {
        if (unitCost >= 0)
            this.unitCost = unitCost;
    }

    public void setInCurrentProductLine(boolean inCurrentProductLine) {
        this.inCurrentProductLine = inCurrentProductLine;
    }

    public String toString() {
        return "Product name: " + productName
                + ", Product Code: " + productCode
                + ", Unit Cost: " + unitCost
                + ", Available: " + inCurrentProductLine;

    }
}