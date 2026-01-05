package devices;

public class Printer {

    public String name;
    public Integer year;
    public static String color;
    public Printer() {
        System.out.println("Hello World !");
    }

    public Printer(String word) {
      //  this();
        String text = "Hello World %s".formatted(word) + " !";
        System.out.println(text);
    }

    public Printer(String name, Integer year) {
        this(name);
        this.year = year;
    }



//    public void print10Times(String text){
//        for(int i = 0; i < 10; i++){
//            System.out.println( i + " " + text);
//        }
//    }
//
//    public static void print20Times(String text){
//        for(int i = 0; i < 20; i++){
//            System.out.println( i + " " + text);
//        }
//    }



}
