import java.util.InputMismatchException;
import java.util.Scanner;

public class menu {
  public static void main(String[] args) {
    Scanner scan = new Scanner(System.in);

    System.out.print("Enter the number of food options you want to input: ");
    int size = scan.nextInt();

    String food[] = new String[size];
    

    do {
      try {
      System.out.println("Menu:");
      System.out.println("1. Input Food Option");
      System.out.println("2. Display Food Options");
      System.out.println("3. Search Food Option via Index");
      System.out.println("4. Search Food Option via Name");
      System.out.println("5. Exit");
      System.out.print("Please enter your choice: ");
      int choice = scan.nextInt();

      if (choice == 1) {
        for (int i = 0; i < size; i++) {
          System.out.print("Enter food option " + (i + 1) + ": ");
          food[i] = scan.nextLine();
        }
        
      } else if (choice == 2) {
        System.out.println("Food Options:");
        for (int i = 0; i < size; i++) {
          System.out.println("Food " + (i + 1) + ": " + food[i]);
        }

      } else if (choice == 3) {
        System.out.print("Enter the index of the food option to search (1 to " + size + "): ");
        int index = scan.nextInt();

        for (int i = 0; i < size; i++) {
          if (index - 1 == i) {
            System.out.println("Food option at index " + index + ": " + food[i]);
          }
        }

      } else if (choice == 4) {
        System.out.print("Enter the name of the food option to search: ");
        scan.nextLine();
        String name = scan.nextLine();

        boolean found = false;
        
        for (int i = 0; i < size; i++) {
          if (food[i].equalsIgnoreCase(name)) {
            System.out.println("Food option found: " + food[i] + " at index " + (i + 1));
            found = true;
            break;
          }
        }

      } else if (choice == 5) {
        System.out.println("Exiting...");
        break;

      } else {
        System.out.println("Invalid choice. Please enter a number between 1 and 4.");

      }
      } catch (InputMismatchException invalid) {
        System.out.println("Invalid input. Please enter a number between 1 and 3.");
        scan.next(); 
        continue;
      }

    } while (true);
    

    scan.close();


  }
}
