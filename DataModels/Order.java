package DataModels;
import java.util.*;

public record Order(String orderId,List<Product> product,String customerEmail) {
    public double getTotalPrice(){
        double total = 0;
        for (Product p : product){
            total += p.price();
        }
        return total;
    }
}
