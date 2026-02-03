import java.util.*;

public class LeapYear1 {
      // Approach 1 : using Nested if
      public static void main(String args[]) {
            int choice;

            do {
                  System.out.println("Enter the year :");

                  Scanner sc = new Scanner(System.in);
                  int year = sc.nextInt();

                  if (year % 4 == 0) {
                        if (year % 100 == 0) {
                              if (year % 400 == 0) {
                                    System.out.println("It's a leap year");
                              } else {
                                    System.out.println("It's not a leap year");

                              }

                        } else {
                              System.out.println(" It's a leap year");
                        }

                  } else {
                        System.out.println("Not a leap year ");
                  }
                  System.out.println("Do you want continue? press 1 for yes or 0 for exit");

                  choice = sc.nextInt();

            } while (choice == 1);
      }
}
