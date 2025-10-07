import java.util.Scanner;
public class Conditional{

    public static void main(String [] args){
        Scanner scanner = new Scanner(System.in);

        int Purchase;


        System.out.println("Enter The Purchase Amount : ");
        Purchase = scanner.nextInt();

        if (Purchase >= 10000){
            System.out.println("35% Discount!");

        }else if(Purchase >= 5000){

            System.out.println("20% Discount!");
        }else if(Purchase >= 1000){

            System.out.println("10% Discount!");
        }else {
            
            System.out.println("No Discount!");
        }



        scanner.close();
    }
}