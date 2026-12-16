
//Program RamdomStats.java
//December 4, 2026
//Generates 500 random numbers between 0 and 500, then displays the occurences of each number


package mastery;

public class RandomStats {
    public static void main(String[] args) {
        
        // Array to store the count for each digit from 0 to 9
        int[] digitCounts = new int[10];

        // Generate 500 random digits (0-9) using Math.random()
        for (int count = 0; count < 500; count++) {
            int digit = (int) (Math.random() * 10);
            digitCounts[digit]++;
        }

        // Print the table headers
        System.out.printf("%-10s %s%n", "Number", "Occurrences");

        // Loop through the array to print each digit and how many times it appeared
        for (int num = 0; num < digitCounts.length; num++) {
            System.out.printf("%-10d %d%n", num, digitCounts[num]);
        }
    }
}

/**
Number     Occurrences
0          44
1          37
2          48
3          60
4          57
5          54
6          47
7          44
8          48
9          61



*/
