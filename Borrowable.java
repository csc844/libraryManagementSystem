package libraryManagementSystem;
interface Borrowable {

    void borrow();

    void returnItem();

    boolean isAvailable();
}