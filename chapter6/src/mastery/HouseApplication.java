//Program HouseApplication.java
//November 10, 2026
//Program utilses methods to make an image of a house



package mastery;

public class HouseApplication {

	public static void main(String[] args) {
        // Declare all methods
		addRoof();
        addBase();
        addWalk();
    }
	// Roof method
    public static void addRoof() {
    	System.out.println("   /\\  ");
    	System.out.println("  /  \\ "); 
    	System.out.println(" /    \\ "); 
    	System.out.println("/______\\"); 
    	
    }
    // method of base of house
    public static void addBase() {
        System.out.println("|      |");
        System.out.println("|      |");
        System.out.println("|      |");
        System.out.println("|______|");
        System.out.println("   **   ");
    }
    // Method for driveway/walk
    public static void addWalk() {
        System.out.println("   ***********   ");
        
    }
}





/*ScreenDump
 * 
   /\  
  /  \ 
 /    \ 
/______\
|      |
|      |
|      |
|______|
   **   
   *********** 
*/