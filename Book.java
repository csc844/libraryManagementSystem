package libraryManagementSystem;
class Book extends LibraryItem implements Borrowable {

    private String author;
    private String isbn;
    private boolean available;

    public Book(String id,String title,String genre,String author, String isbn) {

        super(id,title,genre);
        this.author=author;
        this.isbn=isbn;
        this.available=true;
    }

    @Override
    public void borrow() {
        available=false;
    }

    @Override
    public void returnItem() {
        available=true;
    }

    @Override
    public boolean isAvailable() {
        return available;
    }

    @Override
    public void display() {

        System.out.println(
            getTitle()+" - "+author
        );
    }

    public String getAuthor() {
        return author;
    }
}