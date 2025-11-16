import java.util.ArrayList;
import java.util.Scanner;

public class List {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
//    ArrayList<String> cities = new ArrayList<>();
//    cities.add("Астана");
//    cities.add("Москва");
//    cities.add("Париж");
//    cities.add(0,"Берлин");
//    for (String str : cities) {
//        System.out.println("Город: " + str);
//    }

//        ArrayList <Integer> speeds =new ArrayList<>();
//        speeds.add(120);
//        speeds.add(75);
//        speeds.add(42);
//        speeds.add(60);
//        speeds.add(110);
//        speeds.add(20);
//
//        int sum = 0;
//        for (Integer speed : speeds) {
//            sum += speed;
//        }
//
//        int averageSpeed= sum/ speeds.size();
//        System.out.println("Средняя скорость равна " + averageSpeed + " км/ч");
//
        ArrayList <String> tasks = new ArrayList<>();

 while (true) {
     System.out.println("1. Добавить задачу");
     System.out.println("2. Распечатать все задачи");
     System.out.println("3. Завершить");

     int tap =Integer.parseInt(input.nextLine());
     if (tap == 1) {
         System.out.println("Введите задачу ");
         String task = input.nextLine();
         tasks.add(task);
     } else if (tap == 2) {
         for (String allTasks : tasks) {
             System.out.println(" - " + allTasks);
         }

     } else if (tap == 3) {
         break;
     } else {
         System.out.println("Попробуйте заново. Введена неправильная команда");
     }

 }


















}
}
