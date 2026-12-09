public class Movie extends Product{

        private String director;


    public Movie() {
    }

    public Movie(String name, double price, String director) {
        super(name, price);
        this.director=director;
    }

    public String getDirector() {
        return director;
    }

    public void setDirector(String director) {
        this.director = director;
    }

    @Override
    public double getDiscount() {
        return super.getPrice() - (super.getPrice() * 15 / 100);
    }

    @Override
    public String toString() {
        return  "The Movie name: " +  super.getName() + ", the director: " + director  + ", movie price before discount: " + super.getPrice() + ", book price after discount: " + getDiscount() ;

    }
}
