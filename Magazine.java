package libraryManagementSystem;
class Magazine extends LibraryItem {

    private int issueNumber;
    private String publisher;

    public Magazine(String id,String title,String genre,int issueNumber,String publisher) {

        super(id,title,genre);

        this.issueNumber=issueNumber;
        this.publisher=publisher;
    }

    @Override
    public void display() {

        System.out.println(
            getTitle()+" Issue : "+issueNumber
        );
    }
}