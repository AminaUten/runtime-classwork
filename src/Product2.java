import java.util.ArrayList;
import java.util.HashMap;



public class Product2 {
    public static void main(String[] args) {
        HashMap<String, ArrayList<Product>> products = new HashMap<>();
        products.put("Фрукты", new ArrayList<>() {{
            add(new Product("яблоко", 1290));
            add(new Product("апельсины", 1690));
            add(new Product("мандарины", 1890));
            add(new Product("ананас", 4190));
        }});

        products.put("Овощи", new ArrayList<>() {{
            add(new Product("огурцы", 1290));
            add(new Product("помидоры", 2190));
            add(new Product("капуста", 1500));
        }});

        products.put("Сладкое", new ArrayList<>() {{
            add(new Product("skittles", 490));
            add(new Product("m&m's", 790));
        }});

        int allProducts = 0;
        int allPrice = 0;
        for (String key : products.keySet()) {
            int productsInCategory = 0;
            int priceOfCategory = 0;
            double maxProduct = 0;
            Product minProduct = products.get(key).get(0);
            System.out.println("Категория:" + key);
            for (Product product : products.get(key)) {
                System.out.println("- " + product.name + " (" + product.price + ")");
                if (product.price > maxProduct) {
                    maxProduct = product.price;
                }
                if (product.price < minProduct.price) {
                    minProduct = product;
                }
                productsInCategory +=1;
                allProducts +=1;
                allPrice += product.price;
                priceOfCategory += product.price;
            }
            System.out.println("Количество товаров: " + productsInCategory);
            System.out.println("Сумма цен: " + priceOfCategory);
            System.out.println("Средняя цена: " + priceOfCategory/products.get(key).size());
            System.out.println("Максимальная цена: " + maxProduct);
            System.out.println("Минимальная цена: " + minProduct.price );
            System.out.println(" - - - - - - - - - - - - - - - ");
        }
        System.out.println("Общее количество товаров: " + allProducts);
        System.out.println("Общая сумма всех товаров: " + allPrice);
    }
}
