package encaps;

///  wrapper classes
/// to make it 100 pure objectoriented pprogramming Language;
/// which is converting into the permetive data types to wrapper object clsses
///  there are two types of WRAPPER CLASSES THEY ARE
/// 1) BOXING & AUTO BOXING 2) UNBOXING & AUTO UNBOXING
public class wrapperclas {
    public static void main(String[] args) {
        //BOXING
        ///  which the premtive data tpes -> wrapper class objects
        int a = 10;
        Integer n = a; // auto boxing

        // hardcoded  boxing
        int n1 = 10;
        Integer n2 = Integer.valueOf(n1);

        /// / UNBOXING
        ///  wrapper class objects -> premetive data types
        Integer n3 = 10;
        int n4 = n3; // auto unboxing

        /// HARD CODED UNBOXING
        Integer n5 = 3;
        int n6 = n5.intValue(); // unboxing



    }
}
