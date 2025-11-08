package encaps;


///  THIS KEYword is used for the identify the insatce and the local variable in the
/// setter and getter
/// 2) 2 nd for its main
/// we can use the heap memory to create the n number of instance objects for calling the insatnce variables
/// examples:::
/// ENCAPSULATION IS NOTHING BUT THE GETTERS AND THE SETTERS THE INSTANCE VARIABLE VALUE CAN BE ACCESED THE OTHER CLASS
/// BEACSUE WE USE THE PRIVATE OPERATOR IN THE TIME OF THE DECALRTION INSTANCE VARIABLE
/// if we cant decalre wiht the private there is no encapsulation will be takes place

class Employee {
    private int salary;
    private String name;
    private int age;
Employee(){
    System.out.println("default constructor");
}
    // creating the Setters
    void setSalary(int salary) {
        this.salary = salary;
        //this.salary is the loacl variable //salary is the intsance variable
    }

    int getSalary() {
        return salary;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }
}


    public class encap2main {
    public static void main(String[] args) {
        Employee em = new Employee();
        em.setAge(20);
        em.setSalary(750000);
        em.setName("Akki");
        System.out.println(em.getName() +" "+ em.getAge() +" "+ em.getSalary());
        System.out.println("------------------------------------");
        ///     WE CAN CALL THE MULTIPLE BECAUSE IT STORES IN THE HEAP MEMORY RIGHT
        /// WITH THE REFRENCE ALLOCALTION WHICH MEANS THE OBJECT CREATION
        ///WILL CREATE THE BY DEFAULT REFERENCE VALUE IN THE HEAP
        Employee em2 = new Employee();
        em2.setAge(29);
        em2.setSalary(850000);
        em2.setName("ani");
        System.out.println(em2.getName() +" "+ em2.getAge() +" "+ em2.getSalary());
    }
}


