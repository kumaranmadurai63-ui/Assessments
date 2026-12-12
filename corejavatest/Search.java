package corejavatest;

import java.util.ArrayList;

public class Search {

    public static void main(String[] args) {

        ArrayList<String> cities = new ArrayList<>();

        cities.add("Chennai");
        cities.add("Bangalore");
        cities.add("Mumbai");
        cities.add("Delhi");
        cities.add("Coimbatore");

        String searchCity = "Chennai";

        if (cities.contains(searchCity)) {

            System.out.println("City is Present");
        }
        else {

            System.out.println("City is Not Present");
        }
    }
}
