public class Main {
    public static void main(String[] args) {
        Product product1 = new Product(1, "Car", 15000, "Игрушки");
        Product product2 = new Product(2, "Phone", 16000, "Электроника");
        Product product3 = new Product(1, "Car", 15000, "Игрушки");
        Product[] Product_Basket = {product1, product2, product3};
        System.out.println(product1.toString());
        System.out.println(product2.toString());
        System.out.println(product3.toString());
        Order order = new Order(" Asus ", Product_Basket);
        System.out.println(order);
    }
}