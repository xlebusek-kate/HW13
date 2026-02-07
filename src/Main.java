public class Main {
    public static void main(String[] args) {
        Product product1 = new Product(1, "Xiaomi", 15000, "Телефон");
        Product product2 = new Product(2, "Aplle", 100000, "Телефон");
        Product product3 = new Product(1, "Poco", 50000, "Телефон");
        Product[] basket_Jordan = {product3};
        Product product4 = new Product(1, "Asus", 75000, "Ноутбук");
        Product product5 = new Product(2, "Acer", 50000, "Ноутбук");
        Product product6 = new Product(3, "Honor", 35000, "Ноутбук");
        Product[] basket_Tom = {product4};
        System.out.println(product3.equals(product2));
        Order jordan = new Order(" Jordan ", basket_Jordan);
        Order tom = new Order(" Tom ", basket_Tom);
         System.out.println(jordan.toString() + tom.toString() + "Совпадает? Ответ: "+jordan.equals(tom));



    }
}