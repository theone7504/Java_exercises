import java.util.Scanner;

public class BinarySearch {

    public static int promptUser() {
        Scanner s = new Scanner(System.in); 
        
        while (true) {
            System.out.println("Please enter \"-1\" if your number is smaller, \"1\" if your number is larger, or \"0\" when I found it.");
                int response = s.nextInt();
                if (-1 <= response && response <= 1) {
                    return response;
                } else {
                    System.out.println("Error: Invalid response! Please enter -1, 0, or 1.");
                }
        }
    }

    public static int guessNumber(int minimum, int maximum) {
        //M = (Low + High) / 2
        return minimum + maximum / 2;
    }

    public static int binarySearch(int minimum, int maximum) {
        int currentMin = minimum;
        int currentMax = maximum;

        while (true) {

            int guess = guessNumber(currentMin, currentMax);
            System.out.println("I guess " + guess + ".");
            int answer = promptUser();

            if (answer == 0) {
                return guess;
            } else if (answer == 1) {
                currentMin = guess + 1;
            } else if (answer == -1) {
                currentMax = guess - 1;
            }

        if (currentMin > currentMax) {
                System.out.println("Something went wrong! Are you sure you answered correctly?");
                return -1; 
            }
        }
    }

    public static void main(String[] args) {
        int minimum = 0;
        int maximum = 100;
        System.out.println("Please think of a number between " + minimum + " and " + maximum + "!");
        int answer = binarySearch(minimum, maximum);
        if (answer != -1) {
            System.out.println("Found the number! It is " + answer + ".");
        }
    }
}