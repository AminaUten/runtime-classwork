public class StudentBook {
    public static void main(String[] args) {
    Student amir = new Student();
    amir.name = "Амир";
    amir.age = 18;
    amir.course = "1 курс";

    Book book = new Book();
    book.name = "Дневник памяти";
    book.author = "Николас Спаркс";

    amir.book = book;

    amir.bookInteraction();

    Student zarina = new Student();
    zarina.name = "Зарина";
    zarina.age = 19;
    zarina.course = " 2 курс";
    zarina.bookInteraction();


}
}