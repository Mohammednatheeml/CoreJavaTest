package databaseandadvancedconcepts;


public class Main {

    public static void main(String[] args) {

        // Implementing interface using Lambda Expression
        Greeting g = () -> {
            System.out.println("Welcome to Java Programming!");
        };

        // Calling the method
        g.message();
    }
}
