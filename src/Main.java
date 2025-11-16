import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {
        ArrayList <Product> products = new ArrayList<>();

        Product product1 = new Product("Футболка",8900);
        products.add(product1);

        Product product2 = new Product("Джинсы",23990);
        products.add(product2);

        Product product3 = new Product("Шапка",5500);
        products.add(product3);

        Product product4 = new Product("Кофта",15760);
        products.add(product4);



        double sum = getProductsSum(products);
        System.out.println("Цена всех товаров: " + sum);
    }

    static double getProductsSum(ArrayList<Product> products) {
        double sum = 0;
        for (Product product : products) {
            System.out.println(product.name);
            sum += product.price;
        } return sum;

    }
}
