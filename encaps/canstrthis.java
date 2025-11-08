package encaps;
///  this() is used for the call of the parent constructor
/// it is also called the constructor chaining also
/// super() is call the class the parent of the class
/// if the construcotr is assigned then the seeter is used then the value get cahnged to the setter
/// example
///  int a=10;
/// a =4 // output : 4 right same way
///

class room{
    int num;
    String name;
    String block;

    public room() {
        super();
        System.out.println("zero parameter constructor");
    }
    public room(int num, String name, String block) {
        this(num); // this line call the num constructor after excuring the block it complte the procces of the this block
        this.name = name;
        this.block = block;
        System.out.println("3 parameter constructor");
    }

    public room(int num) {
        this(); // this will be called the parent constructor which is paramer constructor
        this.num = num;
        System.out.println("2 parametr contructor");
    }
    void display(){
        System.out.println(num);
        System.out.println(name);
        System.out.println(block);
    }

    public int getNum() {
        return num;
    }

    public void setNum(int num) {
        this.num = num;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getBlock() {
        return block;
    }

    public void setBlock(String block) {
        this.block = block;
    }
}
public class canstrthis {
    public static void main(String[] args) {
        room rm = new room(1,"akk","A");
        // it means after creting the object it intialise the all next it goes to the next line to excute
        rm.display();
        // constructor is above is saves the time if we use the getter and setters than it can chaNGE THE value the seeter after the implemting if the values
    ///  example
        System.out.println("----------------------------------");

        room rm1 = new room(2,"ajdn","name");
        // here we can change the values using the getters and the setters
        rm1.setBlock("new block");
        rm1.display();
    }

}
