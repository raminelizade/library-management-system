package Library;

public class Book {
    public String name;
    public String author;
    public Genre genre;
    public boolean borrowed;
    public Book (String name, String author, Genre genre, boolean borrowed) {
        this.name = name;
        this.author = author;
        this.genre = genre;
        this.borrowed = borrowed;

    }

    public void  showInfo() {
        System.out.println("Name: " + name);
        System.out.println("Author: " + author);
        System.out.println("Genre: " + genre);
        System.out.println("Borrowed: " + borrowed);
    }





}
