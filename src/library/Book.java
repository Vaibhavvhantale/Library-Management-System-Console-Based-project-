package library;

public class Book {
    private int bookId;
    private String bookName;
    private String authorName;
    private String publisherName;
    private double price;
    private int availableQty;

    public Book(){

    }

    public Book(int bookId, String bookName, String authorName, String publisherName, double price, int availableQty){
        this.bookId = bookId;
        this.bookName = bookName;
        this.authorName = authorName;
        this.publisherName = publisherName;
        this.price = price;
        this.availableQty = availableQty;
    }

    public void setBookDetails(int bookId, String bookName, String authorName, String publisherName, double price, int availableQty){
        this.bookId = bookId;
        this.bookName = bookName;
        this.authorName = authorName;
        this.publisherName = publisherName;
        this.price = price;
        this.availableQty = availableQty;
    }

    public int getBookId(){
        return bookId;
    }
    public String getBookName(){
        return bookName;
    }
    public String getAuthorName(){
        return authorName;
    }
    public String getPublisherName(){
        return publisherName;
    }
    public double getPrice(){
        return price;
    }
    public int getAvailableQty(){
        return availableQty;
    }

    public void displayBookDetails(){
        System.out.println("\n-------- Book Details --------");
        System.out.println("Book Id : "+bookId);
        System.out.println("Book Name: "+bookName);
        System.out.println("Author Name: "+authorName);
        System.out.println("Publisher Name : "+publisherName);
        System.out.println("Book Price : "+price);
        System.out.println("Available quantity: "+availableQty);
    }

    public void updateQuantity(int quantity){
        if (quantity == 0) {
            System.out.println("Invalid quantity!");
            return;
        }

        if(availableQty + quantity >=0){
            availableQty+=quantity;
        }else{
            System.out.println("Insufficient Book quantity");
        }
    }

}
