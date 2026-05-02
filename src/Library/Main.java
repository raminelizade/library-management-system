package Library;

public class Main {
    public static void main(String[] args) {

        Book book = new Book( "Cinayet ve ceza", "Fyodor Dostayevski",Genre.DETECTIVE,true);
        User user = new User("Ramin", "Elizade", "28");
        book.showInfo();


    }


}