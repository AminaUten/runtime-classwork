
import java.util.ArrayList;
import java.util.HashMap;


public class OrderManager {
    HashMap<String, ArrayList<Double>> customersOrders;

    public OrderManager() {
        customersOrders = new HashMap<>();
        ArrayList<Double> orders = new ArrayList<>();
        orders.add(154.43);
        orders.add(5453.98);
        orders.add(8776.65);
        customersOrders.put("Иван И.", orders);

        orders = new ArrayList<>();
        orders.add(25343.54);
        orders.add(420.50);
        customersOrders.put("Ольга С.", orders);

        orders = new ArrayList<>();
        orders.add(325.90);
        customersOrders.put("Александр Т.", orders);

        orders = new ArrayList<>();
        orders.add(253.54);
        orders.add(420.50);
        customersOrders.put("Александр Р.", orders);

        orders = new ArrayList<>();
        orders.add(780.54);
        orders.add(420.50);
        orders.add(36343.54);
        orders.add(2000.50);
        customersOrders.put("Екатерина О.", orders);
    }

    void printAllOrders() {
        for (String name : customersOrders.keySet()) {
            System.out.println("Заказы " + name + ":");
            ArrayList<Double> value = customersOrders.get(name);
            System.out.println(value);
        }
    }

    double getOrdersSum() {
        double sum = 0;
        for (ArrayList<Double> orders : customersOrders.values()) { // Здесь должен быть обход по значениям
            for (double orderPrice : orders) {
                sum += orderPrice;
            }
        }
        return sum;
    }

    void printCustomerOrders(String customerName) {
        if (customersOrders.containsKey(customerName)) { // Проверьте, есть ли указанный ключ в таблице
            System.out.println("Заказы " + customerName + ":");
            System.out.println(customersOrders.get(customerName));
        }
    }


    String getMaxOrderCustomerName() {
        double maxOrder = 0;
        String customerName = "";
        for (String customer : customersOrders.keySet()) {
            double sum = 0;
            for (int i = 0; i < customersOrders.get(customer).size(); i++) {
                sum += customersOrders.get(customer).get(i);
                customerName = customer;
            }
            if (maxOrder < sum) {
                maxOrder = sum;

            }
        }

        return customerName;
    }

    void removeUnprofitableOrders() {
        ArrayList<String> names = new ArrayList<>();// Создайте список клиентов с заказами меньше 5000

        // Наполните список names
        for (String keyName : customersOrders.keySet()) {
            double sum = 0;
            for (int i = 0; i < customersOrders.get(keyName).size(); i++) {
                sum += customersOrders.get(keyName).get(i);
            }
            if (sum < 5000) {
                names.add(keyName);
            }      // Удалите из хеш-таблицы тех, чьи расходы не превышают 5000
        }
        for (String key : names) {
            System.out.println("Клиента " + key + " больше нет в таблице.");
            customersOrders.remove(key);
        }


    }
}

