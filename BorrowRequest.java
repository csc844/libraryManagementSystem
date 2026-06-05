package libraryManagementSystem;
import java.time.LocalDateTime;

class BorrowRequest {

    Member member;
    Book book;

    LocalDateTime requestedAt;

    public BorrowRequest(Member member,Book book) {
        this.member=member;
        this.book=book;
        requestedAt=
            LocalDateTime.now();
    }
}