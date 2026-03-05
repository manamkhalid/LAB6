package com.example.listycity;

import java.util.ArrayList;
import java.util.List;
import java.util.NoSuchElementException;

/**
 * Maintains a collection of City objects and provides basic operations on them.
 */
public class CityList {

    private final List<City> cities = new ArrayList<>();

    /**
     * Inserts a city into the list if it is not already stored.
     * @param city the City object to be added
     * @throws IllegalArgumentException thrown when the city already exists in the list
     */
    public void add(City city) {
        if (cities.contains(city)) {
            throw new IllegalArgumentException();
        }
        cities.add(city);
    }

    /**
     * Determines whether the given city is part of the list.
     * @param city the City to search for
     * @return true if the city is found in the list, otherwise false
     */
    public boolean hasCity(City city) {
        return cities.contains(city);
    }

    /**
     * Removes a city from the list.
     * @param city the City object that should be removed
     * @throws NoSuchElementException thrown if the city is not present
     */
    public void delete(City city) {
        boolean removed = cities.remove(city);
        if (!removed) {
            throw new NoSuchElementException("City not found");
        }
    }

    /**
     * Returns the total number of cities currently stored.
     * @return the size of the city list
     */
    public int countCities() {
        return cities.size();
    }
}