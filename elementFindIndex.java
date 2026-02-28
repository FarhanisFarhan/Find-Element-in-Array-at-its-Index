import java.util.Scanner;

public class x {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter size of array: ");
        int n = sc.nextInt();
        int[] number = new int[n];

        System.out.println("Enter the elements of array:");
        for(int i = 0; i < n; i++) {
            number[i] = sc.nextInt();
        }

        System.out.print("Enter the number to find: ");
        int x = sc.nextInt();

        boolean found = false; // This is our "flag"

        for(int i = 0; i < number.length; i++) {
            if(number[i] == x) {
                System.out.println("x found at index: " + i);
                found = true; // We found it!
                break; // Optional: stop searching once found
            }
        }

        // After the loop finishes, check if we ever flipped the switch
        if (!found) { 
            System.out.println("x not found in the array.");
        }
        
        sc.close();
    }
}