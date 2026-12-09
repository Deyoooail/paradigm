import java.io.*;
import java.util.Scanner;

public class booking {
    // 0 = available, -1 = occupied, positive number = reservation ID
    static int[] tableSeats = {2, 2, 4, 4, 6, 8};
    static int[] tableRes = new int[6];
    static int nextRes = 1001;

    // Load saved reservations and calculate the next unused reservation number.
    public static void loadBookings() throws IOException {
        for(int t = 0; t < tableRes.length; t++){
            tableRes[t] = 0;
        }

        int highestReservation = 1000;
        File bookingFile = new File("bookinglist.txt");

        if(bookingFile.exists()){
            Scanner reader = new Scanner(bookingFile);
            while(reader.hasNextLine()){
                String line = reader.nextLine().trim();
                if(line.length() == 0) continue;

                String[] data = line.split("\\|");
                if(data.length == 2){
                    try{
                        int table = Integer.parseInt(data[0].trim()) - 1;
                        int reservation = Integer.parseInt(data[1].trim());

                        if(table >= 0 && table < tableRes.length){
                            tableRes[table] = reservation;
                            if(reservation > highestReservation){
                                highestReservation = reservation;
                            }
                        }
                    }
                    catch(NumberFormatException e){
                        // Ignore malformed records.
                    }
                }
            }
            reader.close();
        }

        nextRes = highestReservation + 1;
        if(nextRes < 1001) nextRes = 1001;
    }

    // Rewrite the file with the current status of all tables.
    public static void saveBookings() throws IOException {
        FileWriter writer = new FileWriter("bookinglist.txt", false);
        for(int t = 0; t < tableRes.length; t++){
            if(tableRes[t] != 0){
                writer.write((t + 1) + "|" + tableRes[t] + "\n");
            }
        }
        writer.close();
    }

    public static void main(String[] args) throws Exception {
        Scanner inp = new Scanner(System.in);
        int available = 0, table = 0, confirm;

        loadBookings();

        System.out.print("\n========================================================\n");
        System.out.println("                       BOOKING");
        System.out.print("========================================================\n");

        System.out.println("\nAvailable Tables:");
        for(int t = 0; t < 6; t++){
            if(tableRes[t] == 0){
                System.out.printf("   Table %d  (%d seats)%n", t + 1, tableSeats[t]);
                available++;
            }
        }

        if(available == 0){
            System.out.println("\nSorry, all tables are booked.");
            return;
        }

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

        do{
            System.out.printf("\nConfirm booking for Table %d (%d seats)?  [1] Yes  [2] No : ",
                    table, tableSeats[table - 1]);
            confirm = inp.nextInt();
            if(confirm != 1 && confirm != 2){
                System.out.println("Please only select the right numbers, thank you.");
            }
        }while(confirm != 1 && confirm != 2);

        if(confirm == 1){
            int reservationNumber = nextRes;
            tableRes[table - 1] = reservationNumber;
            try{
                saveBookings();
                nextRes++;
                System.out.println("\nBooking confirmed! Your RESERVATION NUMBER is: " + reservationNumber);
                System.out.println("Enter this number in Dine In when you arrive.");
            }
            catch(IOException e){
                tableRes[table - 1] = 0;
                System.out.println("\nUnable to save booking. Check that bookinglist.txt can be written.");
                throw e;
            }
        }
        else{
            System.out.println("\nBooking not saved.");
        }
    }
}
