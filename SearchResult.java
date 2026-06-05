package libraryManagementSystem;
import java.util.List;

class SearchResult<T> {

    List<T> results;

    String query;

    SearchResult(List<T> results,
                 String query){

        this.results=results;
        this.query=query;
    }
}