package AbstarctionOops;

///  we can us the abstacrt methid for the impplementationa nd also we can use the method also in it
abstract class Demo{
    abstract void display();

     int age=10;
    void show(){
        System.out.println("hello world");
    }
    Demo(){
        System.out.println("this is the constructor");
    }
}
class Demo1 extends Demo{
//    Demo1(){
//        super();
//    }
   void chnageage(){
       age = 7;
   }
    public void display(){
        System.out.println("this is the display method");
    }
    void test(){
        System.out.println("this is the tesitng block");
    }

}
class demo2 extends Demo{
    public void display(){
        System.out.println("demo 2 display");
    }
    public void test(){
        System.out.println("demo 2 test");
    }
    void chnageage(){
        age = 7;
    }
}
public class AbstrctionLaunch {
    public static void main(String[] args) {
        Demo demo = new Demo1();
        demo.display();
        demo.show();
        System.out.println(demo.age);
//        Demo1.test().demo;
//        // using the parent reference we cant acces the specilzed method in the Demo1
        demo2 demo1 = new demo2();
        System.out.println(demo1.age);
        demo1.chnageage();
        demo1.display();
        demo1.test();
        demo1.show();
        // we can acces the every method in the class

    }
}
