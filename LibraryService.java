package libraryManagementSystem;
import java.time.LocalDateTime;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Queue;
import java.util.Set;
import java.util.stream.Collectors;

class LibraryService {

    private LibraryCatalog<Book> catalog = new LibraryCatalog<>();

    private Map<String, Member> members = new HashMap<>();

    private Set<String> genres = new HashSet<>();

    private Queue<BorrowRequest> requests = new LinkedList<>();

    public void addMember(Member member) {

        members.put(member.getMemberId(), member);

    }

    public void addBook(Book book) {

        catalog.add(book);

        genres.add(book.getGenre());
    }

    public SearchResult<Book> searchByAuthor(String author) {

        List<Book> result = catalog.getItems()
                .stream()
                .filter(book -> book.getAuthor()
                        .equalsIgnoreCase(author))
                .toList();

        return new SearchResult<>(
                result,
                author);
    }

    public List<Book> getAvailableBooks() {

        return catalog.getItems()
                .stream()
                .filter(Book::isAvailable)
                .toList();
    }

    public List<Book> getSortedByTitle() {

        return catalog.getItems()
                .stream()
                .sorted(
                        Comparator.comparing(
                                Book::getTitle))
                .toList();
    }

    public Map<String, List<Book>> groupByGenre() {

        return catalog.getItems()
                .stream()
                .collect(
                        Collectors.groupingBy(
                                Book::getGenre));
    }

    private Book findBook(String bookId) {

            Book book = catalog.findById(bookId);

            if (book == null) {

                    throw new BookNotFoundException(
                                    "Book Not Found");
            }

            return book;
    }

    private Member findMember(String memberId){

    Member member =
            members.get(memberId);

    if(member == null){

        throw new MemberNotFoundException(
                "Member Not Found"
        );
    }

    return member;
}

public void borrowBook(
        String memberId,
        String bookId)
        throws BookNotAvailableException {

    Member member =
            findMember(memberId);

    Book book =
            findBook(bookId);

    if(!book.isAvailable()) {

        throw new BookNotAvailableException(
                "Book already borrowed"
        );
    }

    book.borrow();

    BorrowRecord record =
            new BorrowRecord(
                    book,
                    member
            );

    member.getHistory()
            .add(record);

    System.out.println(
            "Book borrowed successfully"
    );
}



public void returnBook(
        String memberId,
        String bookId) {

    Member member =
            findMember(memberId);

    Book book =
            findBook(bookId);

    for(BorrowRecord record :
            member.getHistory()) {

        if(record.book == book
           &&
           record.returnedAt == null) {

            record.returnedAt =
                    LocalDateTime.now();

            book.returnItem();

            System.out.println(
                "Book Returned"
            );

            processQueue(book);

            return;
        }
    }
}


private void processQueue(
        Book returnedBook) {

    Iterator<BorrowRequest> iterator =
            requests.iterator();

    while(iterator.hasNext()) {

        BorrowRequest request =
                iterator.next();

        if(request.book ==
                returnedBook) {

            try {

                borrowBook(
                        request.member
                               .getMemberId(),
                        returnedBook
                               .getId()
                );

                iterator.remove();

            } catch(Exception e) {

                e.printStackTrace();
            }

            break;
        }
    }
}





}