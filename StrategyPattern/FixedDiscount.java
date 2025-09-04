package StrategyPattern;

import DataModels.Order;

public class FixedDiscount implements DiscountStrategy{
    private double discount;
    public FixedDiscount(double discount){
        this.discount = discount;
    }
    @Override
    public double applyDiscount(Order order) {
        return order.getTotalPrice() - discount;
    }
    
    
}
