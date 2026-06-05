package libraryManagementSystem;
import java.util.List;
import java.util.Map;

public class Main {

    public static void main(String[] args) {

        LibraryService libraryService = new LibraryService();


        libraryService.addBook(
                new Book(
                        "B1",
                        "Java",
                        "Programming",
                        "Herbert",
                        "111"));

        libraryService.addBook(
                new Book(
                        "B2",
                        "Spring Boot",
                        "Programming",
                        "Craig",
                        "222"));

        libraryService.addBook(
                new Book(
                        "B3",
                        "DSA",
                        "Computer Science",
                        "Mark",
                        "333"));



        libraryService.addMember(
                new Member(
                        "M1",
                        "Ansh",
                        "a@gmail.com"));

        libraryService.addMember(
                new Member(
                        "M2",
                        "Rahul",
                        "r@gmail.com"));






        SearchResult<Book> result = libraryService.searchByAuthor("Herbert");

        for (Book b : result.results) {
            b.display();
        }

        System.out.println();


        libraryService.getAvailableBooks()
                .forEach(Book::display);


  System.out.println();



        libraryService.getSortedByTitle()
                .forEach(Book::display);


  System.out.println();




        Map<String, List<Book>> grouped = libraryService.groupByGenre();

        grouped.forEach(
                (genre, books) -> {

                    System.out.println(
                            genre);

                    books.forEach(
                            Book::display);
                });



                  System.out.println();



        try {
            libraryService.borrowBook(
                    "M1",
                    "B1");
        } catch (BookNotAvailableException e) {
            e.printStackTrace();
        }

 System.out.println();

        try {
            libraryService.borrowBook(
            "M2",
            "B1"
        );
        } catch (BookNotAvailableException e) {
            e.printStackTrace();
        }
 System.out.println();

        libraryService.returnBook(
        "M1",
        "B1"
        );

 System.out.println();



      
     
    }  


}
