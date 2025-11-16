//
//public class Car {
//    String brand;
//    String model;
//    String color;
//
//    Car(String newBrand,String newModel, String newColor) {
//        brand = newBrand;
//        model = newModel;
//        color = newColor;
//
//
//    }
//}



public class Car {
    public static void main(String[] args) {
        String students = "14";
        String applePerStudent = "2";
        int totalApple = 25;
        int students2 = Integer.parseInt(students);
        int applePerStudent2 = Integer.parseInt(applePerStudent);
        if (totalApple > (students2*applePerStudent2) ) {
            System.out.println("Хватает яблок всем студентам");
        } else {
            System.out.println("Нет, не хватает яблок на всех студентов");
        }
    }
}

