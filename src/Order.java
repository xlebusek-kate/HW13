import java.util.Arrays;
import java.util.Objects;

public class Order {

    private String customer;
    private Product[] basket;

    public Order(String customer, Object[] Product_Basket) {
        this.customer = customer;
        this.basket = basket;
    }

    @Override

    public String toString() {
        return "Order [customer=" + customer + ", products=" + Arrays.toString(basket) + "]";
    }
    public boolean equals(Object obj){
        if( this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return  false;
        Order order = (Order) obj;
        return customer == order.customer && Objects.equals(basket,order.basket);
    }
}

