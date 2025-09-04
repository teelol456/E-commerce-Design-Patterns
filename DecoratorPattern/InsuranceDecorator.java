package DecoratorPattern;

import DataModels.Order;
import FactoryMethodPattern.Shipment;

public class InsuranceDecorator extends ShipmentDecorator{
    Order order;
    public InsuranceDecorator(Shipment shipment,Order order) {
        super(shipment);
        this.order = order;
    }

    @Override
    public String getInfo() {
        return super.getInfo() +  " + Insurance";
    }
    @Override
    public double getCost() {
        return super.getCost() + (order.getTotalPrice()*10.0)/100.0;
    }
         
}
