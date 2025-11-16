//public class Methods {
//    public static void main(String[] args) {
//        int age = 16;
//        boolean result = isAdult(age);
//        System.out.println(result);
//    }
//    public static boolean isAdult(int age) {
//        if( age >= 18){
//            return true;
//        }else {
//            return false;
//        }
//
//
//
//
//
//    }
//}

//public class Methods {
//    public static void main(String[] args) {
//        int max = findMax(6,8, 9);
//        System.out.println(max);
//    }
//    public static int findMax(int a, int b, int c) {
//        if (a > b && a > c) {
//            return a;
//        } else if (b > a && b > c) {
//            return b;
//        } else {
//            return c;
//        }
//
//

//
//    }


public class Methods {
    public static void main(String[] args) {
        String country = "Kazakhstan";
        String city = "Astana";

        String category = "Наушники";
        double price = 189_990;

        double priceAfterDiscount = calculateDiscount(category, price);
        double delivery = calculateDelivery(country, city) * 543.64;
        double tax = calculateTax(country, city) * priceAfterDiscount / 100;

        double total = priceAfterDiscount + delivery + tax;

        System.out.println("Доставка: " + delivery);
        System.out.println("Налог: " + tax );
        System.out.println("Стоимость товара: " + priceAfterDiscount);
        System.out.println("Итого: " + total);

    }

    // USA
    //  - New York, Los Angeles - 20%
    //  - для остальных городов USA - 17%
    // Germany
    //  - Berlin - 25%
    //  - для остальных городов Germany - 22%
    // Kazakhstan - 12%
    // для остальных стран - 15%

    public static double calculateDelivery(String country, String city) {
        if (country.equals("USA")) {
            if (city.equals("New York")) {
                return 0;
            } else {
                return 5;
            }
        } else if (country.equals("Germany")) {
            if (city.equals("Hamburg")) {
                return 6;
            } else {
                return 7;
            }
        } else if (country.equals("Kazakhstan")) {
            return 10;
        } else {
            return 15;
        }
    }

    public static double calculateDiscount(String category, double price) {
        if (category.equals("Наушники")) {
            return price * 0.8;
        } else if (category.equals("Ноутбуки") || category.equals("Смартфоны")) {
            return price * 0.85;
        } else {
            return price;
        }
    }

    public static double calculateTax(String country, String city) {
        if (country.equals("USA")) {
            if (city.equals("New York") || city.equals("Los Angeles")) {
                return 20;
            } else {
                return 17;
            }
        } else if (country.equals("Germany")) {
            if (city.equals("Berlin")) {
                return 25;
            } else {
                return 22;
            }
        } else if (country.equals("Kazakhstan")) {
            return 12;
        } else {
            return 15;
        }


    }
}