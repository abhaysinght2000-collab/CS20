package skillbuilders;

public class Reverse {
    public static void main(String[] args) {
    	// array to store integers 0 through 9
    	int[] numbers = new int[10];

   
        for (int i = 0; i < numbers.length; i++) {
            numbers[i] = i;
        }

        System.out.println("Countdown");


        for (int i = numbers.length - 1; i >= 0; i--) {
            System.out.println(numbers[i]);
        }
    }
}