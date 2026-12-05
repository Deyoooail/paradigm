import java.util.Scanner;

public class booking {

    // static = kept even after you go back to the main menu
    static int[] tableSeats = {2, 2, 4, 4, 6, 8};
    static int[] tableRes = new int[6];     // on each table: 0 = available, -1 = someone is eating, else reservation number
    static int nextRes = 1001;              // next reservation number to give out

    public static void main (String [] args){
        Scanner inp = new Scanner (System.in);

        int available, table, confirm;

        System.out.print("\n========================================================\n");
        System.out.println("                       BOOKING");
        System.out.print("========================================================\n");

        // Show available tables
        System.out.println("\nAvailable Tables:");
        available = 0;
        System.out.println();
        for(int t = 0; t < 6; t++){
            if(tableRes[t] == 0){
                System.out.printf("   Table %d  (%d seats)%n", t + 1, tableSeats[t]);
                available = available + 1;
            }
        }

        if(available == 0){
            System.out.println("\nSorry, all tables are booked.");
        }
        else{
            // Customer selects the table they want
            do{
                System.out.print("\nSelect a table number: ");
                table = inp.nextInt();
                if(table < 1 || table > 6){
                    System.out.println("Please only select the right numbers, thank you.");
                }
                else if(tableRes[table - 1] != 0){
                    System.out.println("That table is already booked, please pick another.");
                }
            }while(table < 1 || table > 6 || tableRes[table - 1] != 0);

            // Confirm booking
            do{
                System.out.printf("\nConfirm booking for Table %d (%d seats)?  [1] Yes  [2] No : ", table, tableSeats[table - 1]);
                confirm = inp.nextInt();
                if(confirm != 1 && confirm != 2){
                    System.out.println("Please only select the right numbers, thank you.");
                }
            }while(confirm != 1 && confirm != 2);

            // System provides a reservation number
            if(confirm == 1){
                tableRes[table - 1] = nextRes;
                System.out.println("\nBooking confirmed! Your RESERVATION NUMBER is: " + nextRes);
                System.out.println("Enter this number in Dine In when you arrive.");
                nextRes = nextRes + 1;
            }
            else{
                System.out.println("\nBooking not saved.");
            }
        }
        // END - back to Main Menu
    }
}
