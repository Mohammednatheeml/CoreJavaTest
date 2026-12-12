package corejavaprogramming;


import java.util.ArrayList;
import java.util.Scanner;

public class CitySearch {

    public static void main(String[] args) {

        ArrayList<String> cities = new ArrayList<>();

        Scanner sc = new Scanner(System.in);

    
        cities.add("Chennai");
        cities.add("Coimbatore");
        cities.add("Madurai");
        cities.add("Bangalore");
        cities.add("Mumbai");

       
        System.out.println("Enter city name to search:");
        String search = sc.nextLine();

       
        if (cities.contains(search)) {
            System.out.println(search + " is present in the list");
        } else {
            System.out.println(search + " is not present in the list");
        }

        sc.close();
    }
}
