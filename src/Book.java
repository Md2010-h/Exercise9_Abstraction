public class Book extends Product{


    private String author;

    public Book() {
    }

    public Book(String name, double price, String author) {
        super(name, price);
        this.author = author;
    }


    public String getAuthor() {
        return author;
    }

    public void setAuthor(String author) {
        this.author = author;
    }


    @Override
    public double getDiscount() {
        return   super.getPrice() - (super.getPrice() * 35 / 100) ;
    }

    @Override
    public String toString() {
        return "The Book name: " +  super.getName() + ", the author: " + author  + ", book price before discount: " + super.getPrice() + ", book price after discount: " + getDiscount() ;
    }
}
