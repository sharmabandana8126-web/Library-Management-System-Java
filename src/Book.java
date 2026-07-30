public class Book {

    int book_id;
    String book_name;
    String author_name;
    int price;
    boolean issued;


    public Book(int book_id, String book_name, String author_name, int price) {
        this.book_id = book_id;
        this.book_name = book_name;
        this.author_name = author_name;
        this.price = price;
        this.issued = false;

    }

    public void display() {

        System.out.println("----details----");
        System.out.println(" Book Id : " + book_id);
        System.out.println(" Book Name : " + book_name);
        System.out.println(" Book Author : " + author_name);
        System.out.println(" Book Price : " + price);
        System.out.println(" Book Issued : " + issued);

    }


}
