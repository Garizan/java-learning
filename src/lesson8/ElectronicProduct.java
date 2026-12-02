package lesson8;

import java.math.BigDecimal;

public class ElectronicProduct extends Product{

    private int warrantyMonths;

    public ElectronicProduct(String name, BigDecimal price, int quantity, int warrantyMonths) {
        super(name, price, quantity);
        this.warrantyMonths = warrantyMonths;
    }

    @Override
    public void printInfo() {
        super.printInfo();
        System.out.println("Warranty: " + warrantyMonths + " months");
    }

}
