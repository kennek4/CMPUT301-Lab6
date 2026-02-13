package com.example.listycity;

import java.util.Objects;

/**
 * This class defines a city
 */
public class City implements Comparable<City> {
    private String city;
    private String province;

    /**
     * Creates a city with the given city name and province name
     * @param city name of the city to be created
     * @param province name of the province the city is located in
     */
    City(String city, String province){
        this.city = city;
        this.province = province;
    }

    /**
     * This method returns the name of the city
     * @return city name
     */
    String getCityName(){
        return this.city;
    }

    /**
     * This method returns the name of the province of the city
     * @return province name
     */
    String getProvinceName(){
        return this.province;
    }

    /**
     * This methods compares a city with another for sorting/ordering
     * @param o the other city
     * @return an integer that shows if the city name is greater, less than, or equal to the other city's name
     */
    @Override
    public int compareTo(City o) {
        return this.city.compareTo(o.getCityName());
    }

    /**
     * Used to determine if two cities are the same
     * @param o   the reference object with which to compare.
     * @return a boolean representing if the two cities are the same
     */
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof City)) return false;

        City other = (City) o;
        return Objects.equals(city, other.city) && Objects.equals(province, other.province);
    }

    /**
     * Used to get the hash code of the particular city using its city name and province name.
     * If two cities are the same they would have the same hash
     * @return the hash value of the cit
     */
    @Override
    public int hashCode() {
        return Objects.hash(city, province);
    }
}
