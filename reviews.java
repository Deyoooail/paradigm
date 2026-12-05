import java.io.*;
import java.util.Scanner;

public class reviews {
    public static void main (String [] args) throws Exception {

        int count = 0, total = 0, rating;

        System.out.print("\n========================================================\n");
        System.out.println("                   CUSTOMER REVIEWS");
        System.out.print("========================================================\n\n");

        // Display customer reviews (read from review.txt, each line: orderId|rating|comment)
        File reviewFile = new File("review.txt");
        if(reviewFile.exists()){
            Scanner reader = new Scanner(reviewFile);
            while(reader.hasNextLine()){
                String data[] = reader.nextLine().split("\\|", 3);
                if(data.length == 3){
                    rating = Integer.parseInt(data[1].trim());
                    count = count + 1;
                    total = total + rating;

                    System.out.printf("%d. Order %s  ", count, data[0].trim());
                    for(int s = 0; s < rating; s++){
                        System.out.print("*");
                    }
                    System.out.printf(" (%d/5)  %s%n", rating, data[2]);
                }
            }
            reader.close();
        }

        if(count == 0){
            System.out.println("No reviews yet. Dine with us and be the first!");
        }
        else{
            System.out.println("\nTotal Reviews: " + count);
            System.out.printf("Average Rating: %.1f / 5%n", (double) total / count);
        }
        // END - back to Main Menu
    }
}
