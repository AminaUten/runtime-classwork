package t3_loops;

public class Classwork {
    public static void main(String[] args) {
        int subscribers = 100;
        int users = 0;
        int month = 10;
        for (int i = 1; i <= month; i += 1) {
            users += 1000;
            subscribers += 50;
            System.out.println("Месяц " + i + " - подписчиков: " + subscribers + ", общие просмотры: " + users);
        }
        if (month == 1) {
            System.out.println("За " + month + " месяц набрали " + subscribers + " подписчиков и " + users + " просмотров");
        } else if (month < 5) {
            System.out.println("За " + month + " месяца набрали " + subscribers + " подписчиков и " + users + " просмотров");
        } else {
            System.out.println("За " + month + " месяцев набрали " + subscribers + " подписчиков и " + users + " просмотров");
        }

    }
}