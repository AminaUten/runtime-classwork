import java.util.Scanner;


public class Test {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.println("Введите стоимость товара");
        int productPrice = input.nextInt();

        if ( productPrice >= 100_000) {
            System.out.println("Введите скидку в процентах (от 5 - 50)");
            int discount = input.nextInt();
            if (discount > 50) {
                System.out.println("Ошибка. Данная скидка недоступна");
            } else {
                int discountPercent = (discount * productPrice) / 100;
                productPrice -= discountPercent;
                System.out.println("Применена " + discount + "% скидка: " + discountPercent + " тенге");
            }
        }
        else {
            System.out.println("Скидка недоступна");
        }
        System.out.println("Итого: " + productPrice);



    }
}

