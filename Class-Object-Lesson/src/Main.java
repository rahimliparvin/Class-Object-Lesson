import devices.Printer;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

     //   Printer printer = new Printer();
        //  printer.print10Times("Hello World !");

       // Printer.print10Times("Hello World");

      //  Printer.print20Times("Hello World !");

       // Printer printer = new Printer();
        //Printer printer2 = new Printer("Tigger");
        Printer.color = "Blue";
        Printer printer3 = new Printer("Epson", 2025);
        //System.out.println(printer3.name);
        //System.out.println(printer3.year);
        printer3.color = "Green";
        System.out.println(printer3.color);
        System.out.println(Printer.color);
    }
}