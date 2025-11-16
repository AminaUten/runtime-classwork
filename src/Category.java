public class Category {
    String name;
    Product[] products;

    void addProduct(Product product) {
        for (int i = 0; i < products.length; i++) {
            if (products[i] == null) {
                products[i] = product;
                break;
            }
        }
    }

    void showProducts() {
        for (int i = 0; i < products.length; i++) {
            if (products[i] != null) {
                System.out.println(products[i].name);
            }
        }
    }
}

//    int getProductsCount() {
//        int productsCount = 0;
//        for (int i = 0; i < products.length; i++) {
//            if (products[i] != null) {
//                productsCount++;
//
//            }
//        }
//        return productsCount;
//    }
//
//
//    int getProductsSum() {
//        int sum = 0;
//        for (int i = 0; i < products.length; i++) {
//            if (products[i] != null) {
//                sum += products[i].price;
//
//            }
//        }
//        return sum;
//    }
//

//    int getAverage() {
//       return getProductsSum() / getProductsCount();
//    }
//
//    int getCheapestProduct() {
//        int cheapestProduct = products[0].price;
//        for (int i = 0; i < products.length; i++) {
//            if (products[i] != null) {
//                if (cheapestProduct > products[i].price) {
//                    cheapestProduct = products[i].price;
//                }
//
//            }
//        }  return cheapestProduct;
//    }
//}

