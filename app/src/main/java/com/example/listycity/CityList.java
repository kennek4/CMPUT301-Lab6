package com.example.listycity;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.NoSuchElementException;

/**
 * This class holds a list of city objects
 */
public class CityList {
    private List<City> cities = new ArrayList<>();

    /**
     * This method adds a city to the list of cities
     * if the city doesn't already exist in the list
     * @param city The city to add
     */
    public void add(City city) {
        if (cities.contains(city)) {
            throw new IllegalArgumentException();
        }

        cities.add(city);
    }

    /**
     * THis method returns a sorted list of cities
     * @return Sorted list of cities
     */
    public List<City> getCities() {
        List<City> list = cities;
        Collections.sort(list);
        return list;
    }

    /**
     * This method returns true or false if the given city is found within the list
     * @param city the city to check for
     * @return a boolean representing if the city is in the list or not
     */
    public boolean hasCity(City city) {
        return cities.contains(city);
    }

    /**
     * This method deletes a given city from the list
     * @param city the city to delete from the list
     */
    public void delete(City city) {
        if (!hasCity(city)) {
            throw new NoSuchElementException("Invalid Deletion");
        }

        cities.remove(city);
    }

    /**
     * Returns the number of cities within the list
      * @return the number of cities
     */
    public int countCities() {
        return cities.size();
    }
}
