package libraryManagementSystem;
import java.util.ArrayList;
import java.util.List;

class Member {

    private String memberId;
    private String name;
    private String email;

    private List<BorrowRecord> history =
            new ArrayList<>();

    public Member(String memberId,
                  String name,
                  String email) {

        this.memberId=memberId;
        this.name=name;
        this.email=email;
    }

    public String getMemberId() {
        return memberId;
    }

    public List<BorrowRecord> getHistory() {
        return history;
    }
}