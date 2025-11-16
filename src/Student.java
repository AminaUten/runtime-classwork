public class Student {
    String name;
    int age;
    String course;
    Book book;
    void bookInteraction() {
        if (book != null) {
            System.out.println("Студент " + name + " читает книгу " + book.name);
        } else {
            System.out.println("У студента " + name + " на данный момент нет книги");
        }
    }

}
