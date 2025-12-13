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

        for (String key : products.keySet()) {
            System.out.println(key);
            for (Product product : products.get(key))  {
                System.out.println("- " + product.name + " (" + product.price + ")");
            }
            for (int i = 0; i < products.get(key).size(); i++){
                System.out.println("- " + products.get(key).get(i).name + " (" + products.get(key).get(i).price + ")");
            }

        }
    }
}