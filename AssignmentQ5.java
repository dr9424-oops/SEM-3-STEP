import java.util.Scanner;

public class AssignmentQ5 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter review: ");
        String review = sc.nextLine();

        String[] words = review.split(" ");

        int shortWord = 0;
        int mediumWord = 0;
        int longWord = 0;

        for(String word : words) {

            int len = word.length();

            if(len >= 1 && len <= 4)
                shortWord++;
            else if(len >= 5 && len <= 8)
                mediumWord++;
            else
                longWord++;
        }

        System.out.println("Short: " + shortWord);
        System.out.println("Medium: " + mediumWord);
        System.out.println("Long: " + longWord);

        sc.close();
    }
}