public class Book {

    String name;
    int publishYear;

    public Book(String name, int publishYear) {
        this.name = name;
        this.publishYear = publishYear;
    }

    @Override
    public String toString() {

        return name + " " + publishYear;
    }

}

