import java.util.Scanner;

public class restoscreen{
    public static void main (String [] args){
        Scanner inp = new Scanner (System.in);

        // tables: seats per table, and the reservation number on each table (0 = available)
        int[] tableSeats = {2, 2, 4, 4, 6, 8};
        int[] tableRes = new int[tableSeats.length];
        int nextRes = 1001;     // next reservation number to give out

        int choice;

        do{

          System.out.print("\n========================================================\n");
          System.out.println("            Welcome to DineFlow Restaurant \n           your dining experience, organized\n");
          System.out.print("                      [1] Dine in \n\n                      [2] Booking\n\n                      [3] Check Reviews\n\n                      [0] Exit\n");
          System.out.print("========================================================\n");
         //wapay functions sa 1 and 3 hehe MATAOOO
          do{
              System.out.print("Choose: ");
              if(inp.hasNextInt()){
                  choice = inp.nextInt();
              }
              else{
                  choice = -1;
              }
              inp.nextLine();   // clear the rest of the line
              if(choice != 0 && choice != 2){
                  System.out.println("Please only select the right numbers, thank you.");
              }
          }while(choice != 0 && choice != 2);

          if(choice == 2){

              // ===== 2 BOOKING =====
              // Show available tables
              System.out.println("\n--- Available Tables ---");
              int available = 0;
              for(int t = 0; t < tableSeats.length; t++){
                  if(tableRes[t] == 0){
                      System.out.printf("   Table %d  (%d seats)%n", t + 1, tableSeats[t]);
                      available = available + 1;
                  }
              }

              if(available == 0){
                  System.out.println("Sorry, all tables are booked.");
              }
              else{
                  // Customer selects the table they want
                  int table;
                  boolean tableOk;
                  do{
                      System.out.print("Select a table number: ");
                      if(inp.hasNextInt()){
                          table = inp.nextInt() - 1;
                      }
                      else{
                          table = -1;
                      }
                      inp.nextLine();
                      tableOk = false;
                      if(table < 0 || table >= tableSeats.length){
                          System.out.println("Please only select the right numbers, thank you.");
                      }
                      else if(tableRes[table] != 0){
                          System.out.println("That table is already booked, please pick another.");
                      }
                      else{
                          tableOk = true;
                      }
                  }while(!tableOk);

                  // Confirm booking
                  String answer;
                  do{
                      System.out.printf("Confirm booking for Table %d (%d seats)? (Y/N): ", table + 1, tableSeats[table]);
                      answer = inp.nextLine().trim();
                      if(!answer.equalsIgnoreCase("Y") && !answer.equalsIgnoreCase("N")){
                          System.out.println("Please type Y or N.");
                      }
                  }while(!answer.equalsIgnoreCase("Y") && !answer.equalsIgnoreCase("N"));

                  // System provides a reservation number
                  if(answer.equalsIgnoreCase("Y")){
                      tableRes[table] = nextRes;
                      System.out.println("\nBooking confirmed! Your RESERVATION NUMBER is: " + nextRes);
                      System.out.println("Enter this number in Dine In when you arrive.");
                      nextRes = nextRes + 1;
                  }
                  else{
                      System.out.println("Booking not saved.");
                  }
              }
              // END - back to Main Menu
          }

       }while(choice != 0);

        System.out.println("Thank you for choosing DineFlow. See you soon!");
        inp.close();
    }

}
