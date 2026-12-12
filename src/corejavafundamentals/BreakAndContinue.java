package corejavafundamentals;

public class BreakAndContinue {
	public static void main(String[] args) {
		
		//Break example
		for (int i = 1; i <= 5; i++) {
		    if (i == 3) {
		        break; // Terminates the loop entirely
		    }
		    System.out.println(i);
		}

		
		//Continue example
		for (int i = 1; i <= 5; i++) {
		    if (i == 3) {
		        continue; // Skips printing 3, jumps to i = 4
		    }
		    System.out.println(i);
		}

	}
}
