import java.util.ArrayList;
import java.util.HashMap;


public class HashmapArrays {
    public static void main(String[] args) {

        HashMap<String, ArrayList<Double>> students = new HashMap<>();
        ArrayList<Double> bob = new ArrayList<>();
        bob.add(87.3);
        bob.add(91.3);
        bob.add(88.0);
        students.put("Bob", bob);


        ArrayList<Double> tom = new ArrayList<>();
        tom.add(89.3);
        tom.add(79.1);
        tom.add(90.5);
        students.put("Tom", tom);


        ArrayList<Double> sam = new ArrayList<>();
        sam.add(90.1);
        sam.add(96.1);
        sam.add(90.5);
        students.put("Sam", sam);

        calculateAverageGrade(students);



    }

    public static void calculateAverageGrade(HashMap<String, ArrayList<Double>> name) {
        for (String key : name.keySet()) {
            double sum = 0;
            double average = 0;
            for (int i = 0; i < name.get(key).size(); i++) {
                sum += name.get(key).get(i);
            }
            average += sum / name.get(key).size();

            System.out.println("Средний показатель у " + key + " равен " + average);
        }
    }
}