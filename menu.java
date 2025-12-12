import java.util.Scanner;

public class menu {
  public static void main(String[] args) {
    Scanner scan = new Scanner(System.in);

    System.out.print("Enter the number of food options you want to input: ");
    int size = scan.nextInt();

    String food[] = new String[size];
    

    do {


      System.out.println("Menu:");
      System.out.println("1. Input Food Option");
      System.out.println("2. Display Food Options");
      System.out.println("3. Exit");
      System.out.print("Please enter your choice: ");

      int choice = scan.nextInt();

      
    } while (true);
  }
}
