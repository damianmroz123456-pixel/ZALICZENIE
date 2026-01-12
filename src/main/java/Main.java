import java.util.Scanner;
public class Main {
  public static void main(String[] args) {
    Scanner input = new Scanner(System.in);
    System.out.print("Podaj łancuch znaków: ");
    String lancuch = input.nextLine();
    System.out.println("Podaj znak do usunięcia: ");
    char znak = input.next().charAt(0);
    String wynik = lancuch.replace(String.valueOf(znak), "");
    System.out.println("Przetworzony łancuch: " + wynik);
    System.out.println("Znak został usunięty tyle razy: " + (lancuch.length() - wynik.length()));
    input.close();
  }
}