import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.Map;

public class BookDB {
    private static Map<String, Book> book = new LinkedHashMap<String, Book>();
    static{
        book.put("1", new Book("1", "Java"));
        book.put("2", new Book("2", "Java2"));
        book.put("3", new Book("3", "Java3"));
        book.put("4", new Book("4", "Java4"));
        book.put("5", new Book("5", "Java5"));
    }
    public static Collection<Book>getAll(){
        return book.values();
    }
    public static Book GetBook(String id){
        return book.get(id);
    }
}
