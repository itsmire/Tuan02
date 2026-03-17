package iuh.fit.tax.decorator;

import iuh.fit.tax.strategy.TaxStrategy;

public class DiscountDecorator implements TaxStrategy {

    private TaxStrategy taxStrategy;
    private double discount;

    public DiscountDecorator(TaxStrategy taxStrategy, double discount) {
        this.taxStrategy = taxStrategy;
        this.discount = discount;
    }

    @Override
    public double calculateTax(double price) {

        double tax = taxStrategy.calculateTax(price);

        return tax - discount;
    }

}