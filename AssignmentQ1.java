import java.util.Scanner;
public class AssignmentQ1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of seat numbers: ");
        int n = sc.nextInt();

        int[] seat = new int[n];

        System.out.println("Enter seat numbers:");
        for(int i = 0; i < n; i++) {
            seat[i] = sc.nextInt();
        }

        boolean found = false;

        for(int i = 0; i < n; i++) {
            for(int j = i + 1; j < n; j++) {
                if(seat[i] == seat[j]) {
                    System.out.println("Duplicate Seat Number Found: " + seat[i]);
                    found = true;
                }
            }
        }

        if(!found) {
            System.out.println("No Duplicate Seats Found");
        }

        sc.close();
    }
}