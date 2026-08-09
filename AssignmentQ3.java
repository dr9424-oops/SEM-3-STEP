import java.util.Scanner;

public class AssignmentQ3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter signal string: ");
        String signal = sc.nextLine();

        char maxChar = signal.charAt(0);
        int maxCount = 1;

        int count = 1;

        for(int i = 1; i < signal.length(); i++) {

            if(signal.charAt(i) == signal.charAt(i - 1)) {
                count++;
            } else {
                count = 1;
            }

            if(count > maxCount) {
                maxCount = count;
                maxChar = signal.charAt(i);
            }
        }

        System.out.println("Longest Streak: '" + maxChar + "' repeated " + maxCount + " times");

        sc.close();
    }
}