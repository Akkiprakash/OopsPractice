package encaps;
///  consructor dosent have a return type
/// same name that of the class name dosnt have any explicity return type
/// and constrctor is invoked during the object creation/instace creation
/// 2 WAYS -> if the constructor is used in encapusklation there is no use of the setter
/// EXAMPLE
/// we can create the muiltple construcotr in the class witht the different parameters
/// object inovked in the object creation
class Dog{
    private String name;
    private int price;
    private String breed;

//    Dog(){  /// DEFAULT CONSTRUCTOR THE JAVA COMPILER CREATES BY DEFAULT IF THE PROGRAMMER ID NOT USED THE CONSTRUCTOR COINCEPR
//        super();
//    }
    Dog(String name,int price,String breed){
        this.name = name;
        this.price = price;
        this.breed = breed;
    }
//    Dog(){
//        System.out.println("default constructor");
//    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getPrice() {
        return price;
    }

    public void setPrice(int price) {
        this.price = price;
    }

    public String getBreed() {
        return breed;
    }

    public void setBreed(String breed) {
        this.breed = breed;
    }
}
public class launchconstructor {
    public static void main(String[] args) {
    Dog dog = new Dog("julli",100,"hybrid");
        System.out.println(dog.getBreed());
        System.out.println(dog.getPrice());
        Dog d1 = new Dog("dfs",123,"ew");
        System.out.println(d1.getPrice());
        ///  but we cant leave just creating the instnce
        ///  because we already intilise the parameterize constructor so we cant
        ///  it comes to default constructor //

//        Dog dog = new Dog();
    }
}
