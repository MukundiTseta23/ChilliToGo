
package chillitogo.java;

 import java.util.Scanner;

public class ChilliToGoJava {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Adult meals: ");
        int adults = sc.nextInt();
        
        System.out.print("Child meals: ");
        int kids = sc.nextInt();
        
        double total = (adults * 7) + (kids * 4);
        
        System.out.println("Total cost: $" + total);
        
        sc.close();
    }
}