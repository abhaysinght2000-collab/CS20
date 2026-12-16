
//Program CountConsonants.java
//December 4, 2026
//User enters a string, program counts the amount of consonants


package mastery;

import java.util.Scanner;

public class CountConsants
{
	
    public static void main(String[] args) 
    {
        // An array (0-25) which is tied to a letter from A to Z
    	
        int[] letterCounts = new int[26];
        
        Scanner userinput = new Scanner(System.in);

        // Prompt the user for a phrase and convert it to upper  case
        System.out.print("Enter a phrase: ");
        
        String phrase = userinput.nextLine().toUpperCase();
        
        // Loop through each character in the phrase
        
        for (char ch : phrase.toCharArray()) {
            // Check if the character is a letter and NOT a vowel
            if (Character.isLetter(ch) && ch != 'A' && ch != 'E' && ch != 'I' && ch != 'O' && ch != 'U') 
            {
                letterCounts[ch - 'A']++;
            }
        }

        // Variable to store the total number of consonants
        int totalConsonants = 0;

        // Loop through the array to add up all the consonant counts
        for (int i = 0; i < 26; i++) {
            totalConsonants += letterCounts[i];
        }

        // Display the final consonant count
        System.out.println("Number of consonants: " + totalConsonants); }
}


/**
Enter a phrase: wired guy
Number of consonants: 5


*/
