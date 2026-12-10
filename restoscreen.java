import java.util.Scanner;

public class restoscreen{
    public static void main (String [] args) throws Exception {
        Scanner inp = new Scanner (System.in);

        int choice, cho, ice;

      do{

        do{

          choice = 0;
          cho = 1;
          ice = 0;

          System.out.print("\n\n========================================================\n");
          System.out.println("            Welcome to DineFlow Restaurant \n           your dining experience, organized\n");
          System.out.print("                      [1] Dine in \n\n                      [2]Booking\n\n                      [3]Check Reviews\n\n                      [0]Exit\n");
          System.out.print("========================================================\n");
          choice = inp.nextInt();
            if(choice < 0 || choice > 3){
                System.out.println(" ");
                System.out.println("Please only select the right numbers, thank you.");
            }
            else{
                cho = 0;
            }

       }while(cho != ice);

       if(choice == 1){
           dinein.main(args);    // go to dine in, then come back to the main menu
       }
       else if(choice == 2){
           booking.main(args);   // go to booking, then come back to the main menu
       }
       else if(choice == 3){
           reviews.main(args);   // go to reviews, then come back to the main menu
       }

      }while(choice != 0 && dinein.finished == 0);   // stop on Exit, or when Dine In reaches END

        if(choice == 0){
            System.out.println("Thank you for choosing DineFlow. See you soon!");
        }
    }

}
