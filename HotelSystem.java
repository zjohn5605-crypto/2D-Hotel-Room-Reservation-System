package zamora;

import java.util.Scanner;

public class HotelSystem {
    public static void main(String[] args) {

  int[][] hotel = new int[7][5];
  Scanner input = new Scanner(System.in);
  int choice = 0;

   while (choice != 4) {
	   
   System.out.println("\n=== HOTEL RESERVATION SYSTEM ===");
    System.out.println("1. View Rooms");
      System.out.println("2. Check In");
      System.out.println("3. Check Out");
     System.out.println("4. Exit");
   System.out.print("Enter choice: ");
   
   choice = input.nextInt();

   switch (choice) {
    case 1:
      System.out.println("\n--- Current Room Status ---");
        for (int f = 6; f >= 0; f--) {
      System.out.print("Floor " + (f + 1) + ": ");
        for (int r = 0; r < 5; r++) {
      System.out.print("[" + hotel[f][r] + "]");
                        }
      System.out.println();
                    }
     break;

     case 2:
       System.out.print("Enter floor (1-7): ");
         int inFloor = input.nextInt() - 1; // Adjust for 0-based index
       System.out.print("Enter room (1-5): ");
         int inRoom = input.nextInt() - 1;
       if (inFloor >= 0 && inFloor < 7 && inRoom >= 0 && inRoom < 5) {
       if (hotel[inFloor][inRoom] == 0) {
                            hotel[inFloor][inRoom] = 1;
       System.out.println("Check-in successful!");
                        } else {
       System.out.println("Error: Room already occupied.");
                        }
                    } else {
       System.out.println("Invalid floor or room number.");
                    }
      break;
      
      case 3:
       System.out.print("Enter floor (1-7): ");
        int outFloor = input.nextInt() - 1;
       System.out.print("Enter room (1-5): ");
        int outRoom = input.nextInt() - 1;

        if (outFloor >= 0 && outFloor < 7 && outRoom >= 0 && outRoom < 5) {
        if (hotel[outFloor][outRoom] == 1) {
                            hotel[outFloor][outRoom] = 0;
       System.out.println("Check-out successful!");
                        } else {
       System.out.println("Error: Room is already empty.");
                        }
                    } else {
       System.out.println("Invalid floor or room number.");
                    }
      break;

      case 4:
       System.out.println("Exiting system. Goodbye!");
                    break;

                default:
       System.out.println("Invalid option. Please try again.");
            }
        }
        input.close();
    }
}