import java.util.Scanner;

public class AssignmentQ4 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of items: ");
        int n = sc.nextInt();

        int[] A = new int[n];
        int[] B = new int[n];

        System.out.println("Enter Section A quantities:");
        for(int i = 0; i < n; i++)
            A[i] = sc.nextInt();

        System.out.println("Enter Section B quantities:");
        for(int i = 0; i < n; i++)
            B[i] = sc.nextInt();

        int sumA = 0, sumB = 0;
        int max = A[0];
        String section = "A";
        int index = 0;

        for(int i = 0; i < n; i++) {
            sumA += A[i];
            if(A[i] > max) {
                max = A[i];
                section = "A";
                index = i;
            }
        }

        for(int i = 0; i < n; i++) {
            sumB += B[i];
            if(B[i] > max) {
                max = B[i];
                section = "B";
                index = i;
            }
        }

        System.out.println("Section A Total: " + sumA);
        System.out.println("Section B Total: " + sumB);

        if(sumA == sumB)
            System.out.println("Status: Balanced");
        else
            System.out.println("Status: Not Balanced");

        System.out.println("Highest Quantity: " + max +
                " (Section " + section + ", Item " + (index + 1) + ")");

        sc.close();
    }
}