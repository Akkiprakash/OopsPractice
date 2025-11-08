package encaps;


// encapsulation assing the private variable and accesd by the local variable
class book
{
    private String name;
    private int page;

     void setname(String n){
        name=n;
    }
    String  getname(String name){
         return name;
    }
    void setpage(int pg){
         page = pg;
    }
    int getPage(int page){
         return page;
    }
}

public class en1 {
    public static void main(String[] args) {
        book b = new book();
        // set the values 1 st then we can accces
//        b.setname("heel");
//        b.setpage(200);
        System.out.println(b.getname("commic"));
        System.out.println(b.getPage(100));
    }
}
