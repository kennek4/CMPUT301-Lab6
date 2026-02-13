package com.example.listycity;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertThrows;
import static org.junit.Assert.assertTrue;

import org.junit.Test;

import java.util.NoSuchElementException;

public class CityListTest {
    private CityList mockCityList() {
        CityList cityList = new CityList();
        cityList.add(mockCity());
        return cityList;
    }

    private City mockCity() {
       return new City("Edmonton", "Alberta");
    }

    @Test
    public void testAdd() {
       CityList cityList = mockCityList();
       assertEquals(1, cityList.getCities().size());
       City city = new City("Regina", "Saskatchewan");
       cityList.add(city);
       assertEquals(2, cityList.getCities().size());
       assertTrue(cityList.getCities().contains(city));
    }

    @Test
    public void testAddException() {
        CityList cityList = mockCityList();
        City city = new City("Yellowknife", "Northwest Territories");
        cityList.add(city);
        assertThrows(IllegalArgumentException.class, () -> {
            cityList.add(city);
        });
    }

    @Test
    public void testGetCities() {
        CityList cityList = mockCityList();
        assertEquals(0, mockCity().compareTo(cityList.getCities().get(0)));
        City city = new City("Charlottetown", "Prince Edward Island");
        cityList.add(city);
        assertEquals(0, city.compareTo(cityList.getCities().get(0)));
        assertEquals(0, mockCity().compareTo(cityList.getCities().get(1)));
    }

    @Test
    public void testHasCity() {
        CityList cityList = mockCityList();
        City sameCity = new City("Edmonton", "Alberta");
        assertTrue(cityList.hasCity(sameCity));
        assertTrue(cityList.hasCity(new City("Edmonton", "Alberta")));
        assertFalse(cityList.hasCity(new City("Seoul", "Gyeonggi-do")));
    }

    @Test
    public void testDelete() {
        CityList cityList = mockCityList();
        City seoul = new City("Seoul", "Gyeonggi-do");
        cityList.add(seoul);
        cityList.delete(new City("Seoul", "Gyeonggi-do"));

        assertFalse(cityList.hasCity(seoul));
        assertThrows(NoSuchElementException.class, () -> {
            cityList.delete(new City("Seoul", "Gyeonggi-do"));
        });
    }

    @Test
    public void testCountCities() {
        CityList cityList = mockCityList();
        assertEquals(1, cityList.countCities());
        City raincouver = new City("Vancouver", "British Columbia");
        City chorono = new City("Toronto", "Ontario");

        cityList.add(raincouver);
        assertEquals(2, cityList.countCities());

        cityList.add(chorono);
        assertEquals(3, cityList.countCities());
    }
}
