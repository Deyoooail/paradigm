import java.io.*;
import java.util.Scanner;

public class dinein {

    static int finished = 0;    // 1 = the customer reached an END in the flowchart, program stops
    public static void main (String [] args) throws Exception {
        Scanner inp = new Scanner (System.in);

        // food menu
        String[] food = {"Chicken Adobo", "Pork Sinigang", "Fried Chicken", "Pancit Canton", "Rice", "Iced Tea"};
        int[] price = {150, 180, 160, 120, 25, 40};
        int[] qty = new int[6];
        //matao matao matao
        int hasBooking, resNum, atTable, available, pick, another, item, amount, ordered, total, showPrice, wantReview, rating, orderId, waitTime, arrived;
        String items = "";
        int table = -1;             // table the customer sits at (-1 = none yet)
        int checkTables = 0;        // 1 = go to "Check available tables"
        int goToMenu = 0;           // 1 = customer is seated, show the food menu
        String comment;
        
        //matao matao
        
        System.out.print("\n========================================================\n");
        System.out.println("                       DINE IN");
        System.out.print("========================================================\n");

        // Do you have a booking?
        do{
            System.out.print("\nDo you have a booking?  [1] Yes  [2] No : ");
            hasBooking = inp.nextInt();
            if(hasBooking != 1 && hasBooking != 2){
                System.out.println("Please only select the right numbers, thank you.");
            }
        }while(hasBooking != 1 && hasBooking != 2);

        if(hasBooking == 1){
            // Customer inputs reservation number -> Valid? (NO = re-enter)
            do{
                System.out.print("\nEnter your reservation number (0 to go back): ");
                resNum = inp.nextInt();
                table = -1;
                for(int t = 0; t < 6; t++){
                    if(resNum > 0 && booking.tableRes[t] == resNum){
                        table = t;
                    }
                }
                if(resNum != 0 && table == -1){
                    System.out.println("Invalid reservation number, please re-enter.");
                }
            }while(resNum != 0 && table == -1);

            if(table != -1){
                // Proceed to the reserved table
                System.out.printf("\nPlease proceed to your reserved Table %d (%d seats).%n", table + 1, booking.tableSeats[table]);

                // Are you now at your table?
                do{
                    System.out.print("\nAre you now at your table?  [1] Yes  [2] No : ");
                    atTable = inp.nextInt();
                    if(atTable != 1 && atTable != 2){
                        System.out.println("Please only select the right numbers, thank you.");
                    }
                }while(atTable != 1 && atTable != 2);

                if(atTable == 1){
                    booking.tableRes[table] = -1;   // table is now in use
                    goToMenu = 1;
                }
                else{
                    table = -1;
                    checkTables = 1;
                }
            }
        }
        else{
            // WALK-IN CUSTOMER (no reservation)
            System.out.println("\nWelcome, walk-in customer!");
            checkTables = 1;
        }

        if(checkTables == 1){
            // Check available tables -> Show available tables on screen
            System.out.println("\n--- Available Tables ---");
            available = 0;
            for(int t = 0; t < 6; t++){
                if(booking.tableRes[t] == 0){
                    System.out.printf("   Table %d  (%d seats)%n", t + 1, booking.tableSeats[t]);
                    available = available + 1;
                }
            }

            // Customer chooses a table?
            if(available == 0){
                System.out.println("\nSorry, no tables are available right now.");
                pick = 0;
            }
            else{
                do{
                    System.out.print("\nChoose a table number (0 = don't choose): ");
                    pick = inp.nextInt();
                    if(pick < 0 || pick > 6){
                        System.out.println("Please only select the right numbers, thank you.");
                    }
                    else if(pick != 0 && booking.tableRes[pick - 1] != 0){
                        System.out.println("That table is not available, please pick another.");
                    }
                }while(pick < 0 || pick > 6 || (pick != 0 && booking.tableRes[pick - 1] != 0));
            }

            if(pick != 0){
                // Proceed to the chosen table
                table = pick - 1;
                booking.tableRes[table] = -1;   // table is now in use
                System.out.printf("\nPlease proceed to Table %d (%d seats).%n", table + 1, booking.tableSeats[table]);
                goToMenu = 1;
            }
            else{
                // Book for another day?
                do{
                    System.out.print("\nWould you like to book for another day?  [1] Yes  [2] No : ");
                    another = inp.nextInt();
                    if(another != 1 && another != 2){
                        System.out.println("Please only select the right numbers, thank you.");
                    }
                }while(another != 1 && another != 2);

                if(another == 1){
                    booking.main(args);     // go to 2. BOOKING
                }
                else{
                    System.out.println("\nThank you, come again!");
                    finished = 1;   // END
                }
            }
        }

        if(goToMenu == 1){
            // MENU is shown, customer places order
            ordered = 0;
            do{
                System.out.println("\n------------------- MENU -------------------");
                for(int i = 0; i < 6; i++){
                    System.out.printf("   [%d] %-15s P%d%n", i + 1, food[i], price[i]);
                }
                System.out.println("   [0] Done ordering");

                do{
                    System.out.print("\nChoose an item: ");
                    item = inp.nextInt();
                    if(item < 0 || item > 6){
                        System.out.println("Please only select the right numbers, thank you.");
                    }
                }while(item < 0 || item > 6);

                if(item != 0){
                    do{
                        System.out.print("\nHow many? (1-20): ");
                        amount = inp.nextInt();
                        if(amount < 1 || amount > 20){
                            System.out.println("Please only enter 1 to 20, thank you.");
                        }
                    }while(amount < 1 || amount > 20);

                    qty[item - 1] = qty[item - 1] + amount;
                    ordered = ordered + amount;
                    System.out.printf("\nAdded %d x %s.%n", amount, food[item - 1]);
                }
                else if(ordered == 0){
                    System.out.println("\nPlease order at least one item.");
                }
            }while(item != 0 || ordered == 0);

            // matao
            waitTime = 5 + ordered;
            if(waitTime > 15){
                waitTime = 15;
            }
            System.out.printf("\nYour order was sent to the kitchen. Estimated waiting time: %d minutes.%n", waitTime);

            do{
                System.out.print("\nWaiting... ");
                for(int s = waitTime; s >= 1; s--){
                    System.out.print(s + " min  ");
                    Thread.sleep(1000);     // 1 second = 1 minute
                }
                System.out.println("\nTime's up!");

                // matao
                do{
                    System.out.print("\nHas your order arrived?  [1] Yes  [2] No, follow up : ");
                    arrived = inp.nextInt();
                    if(arrived != 1 && arrived != 2){
                        System.out.println("Please only select the right numbers, thank you.");
                    }
                }while(arrived != 1 && arrived != 2);

                if(arrived == 2){
                    System.out.printf("\nFollow-up sent! The kitchen is rushing the order for Table %d. About 5 more minutes.%n", table + 1);
                    waitTime = 5;   // 5 more minutes after a follow-up
                }
            }while(arrived == 2);

            // Food is served, customer eats
            System.out.println("\nYour food is served. Enjoy your meal!");

            // [ SHOW PRICE ] button
            do{
                System.out.print("\nPress [1] SHOW PRICE : ");
                showPrice = inp.nextInt();
            }while(showPrice != 1);

            // Total price is displayed
            total = 0;
            System.out.println("\n----------------- YOUR BILL -----------------");
            for(int i = 0; i < 6; i++){
                if(qty[i] > 0){
                    System.out.printf("   %-15s x%-3d P%d%n", food[i], qty[i], qty[i] * price[i]);
                    total = total + qty[i] * price[i];
                    items = items + food[i] + " x" + qty[i] + "  ";
                }
            }
            System.out.printf("   TOTAL                  P%d%n", total);

            // Customer pays
            do{
                System.out.print("\nEnter payment amount: P");
                amount = inp.nextInt();
                if(amount < total){
                    System.out.printf("Not enough, please pay at least P%d.%n", total);
                }
            }while(amount < total);
            System.out.printf("\nPayment received. Your change is P%d.%n", amount - total);
            booking.tableRes[table] = 0;    // customer leaves, table is free again

            // save the order to orderlist.txt (Order ID = number of saved orders + 1)
            orderId = 1;
            File orderFile = new File("orderlist.txt");
            if(orderFile.exists()){
                Scanner reader = new Scanner(orderFile);
                while(reader.hasNextLine()){
                    reader.nextLine();
                    orderId = orderId + 1;
                }
                reader.close();
            }
            FileWriter writer = new FileWriter("orderlist.txt", true);
            writer.write(orderId + " | Table " + (table + 1) + " | " + items + "| Total P" + total + " | Paid P" + amount + " | Change P" + (amount - total) + "\n");
            writer.close();
            System.out.println("\nYour Order ID is: " + orderId);

            // Do you want to leave a review?
            do{
                System.out.print("\nDo you want to leave a review?  [1] Yes  [2] No : ");
                wantReview = inp.nextInt();
                if(wantReview != 1 && wantReview != 2){
                    System.out.println("Please only select the right numbers, thank you.");
                }
            }while(wantReview != 1 && wantReview != 2);

            if(wantReview == 1){
                // Customer writes & submits a review
                do{
                    System.out.print("\nRate us from 1 to 5: ");
                    rating = inp.nextInt();
                    if(rating < 1 || rating > 5){
                        System.out.println("Please only enter 1 to 5, thank you.");
                    }
                }while(rating < 1 || rating > 5);

                inp.nextLine();     // clear the Enter left after the number
                System.out.print("\nWrite your review: ");
                comment = inp.nextLine();

                // save the review to review.txt
                FileWriter reviewWriter = new FileWriter("review.txt", true);
                reviewWriter.write(orderId + "|" + rating + "|" + comment + "\n");
                reviewWriter.close();
                System.out.println("\nReview sent, thank you!");
            }
            else{
                System.out.println("\nThank you for dining with us!");
            }
            finished = 1;   // END
        }
    }
}
