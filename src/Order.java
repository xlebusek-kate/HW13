import java.util.Arrays;

public class Order {

    private String customer;
    private Object[] Product_Basket;

    public Order(String customer, Object[] Product_Basket) {
        this.customer = customer;
        this.Product_Basket = Product_Basket;
    }

    @Override
    public String toString() {
        return "Order [customer=" + customer + ", products=" + Arrays.toString(Product_Basket) + "]";


    }
}
