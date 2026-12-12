package corejavafundamentals;


import java.util.Scanner;

public class CharacterCount {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter a String:");
        String str = sc.nextLine();

        int count = 0;

        char[] ch = str.toCharArray();

        for (int i = 0; i < ch.length; i++) {
            count++;
        }

        System.out.println("Character count: " + count);
    }
}

