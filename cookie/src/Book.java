public class Book {
    private static final long serialVersionUID = 1L;
    private String id;
    private String name;
    public Book(){
    }
    public Book(String id, String name){
        this.id = id;
        this.name = name;
    }
    public String getId() {
        return id;
    }
    public void setId(String Id) {
        this.id = Id;
    }
    public String getName() {
        return name;
    }
    public void setName(String Name) {
        this.name = Name;
    }

}
