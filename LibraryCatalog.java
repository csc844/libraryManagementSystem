package libraryManagementSystem;
import java.util.*;

class LibraryCatalog<T extends LibraryItem> {

    private List<T> items =
            new ArrayList<>();

    public void add(T item){
        items.add(item);
    }

    public List<T> getItems(){
        return items;
    }

    public T findById(String id){

        for(T item : items){

            if(item.getId().equals(id))
                return item;
        }

        return null;
    }

    
}