package libraryManagementSystem;
import java.time.LocalDateTime;

class BorrowRecord {

    Book book;
    Member member;

    LocalDateTime borrowedAt;
    LocalDateTime returnedAt;

    public BorrowRecord(Book book,Member member) {

        this.book=book;
        this.member=member;
        this.borrowedAt=LocalDateTime.now();
    }
}