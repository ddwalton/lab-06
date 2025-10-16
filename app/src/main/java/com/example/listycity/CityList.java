package com.example.listycity;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;


/**
 * Holds a List of City objects
 * */
public class CityList {
    public List<City> getCities() {
        return cities;
    }

    public void setCities(List<City> cities) {
        this.cities = cities;
    }

    /**
     *
     * @param cities
     * @return
     *      A list of cities sorted based on their names
     */
    public List<City> getCities(List<City> cities) {
        List<City> list = cities;
        Collections.sort(list);
        return list;
    }

    /**
     *
     * @param city
     * @return
     *      Returns true if city is in CityList, else returns false
     */
    public boolean hasCity(City city) {
        return cities.contains(city);
    }

    public void delete(City city) {
        if (!hasCity(city)) {
            throw new IllegalArgumentException();
        }
        cities.remove(city);
    }

    private List<City> cities = new ArrayList<>();

    /**
     * Adds a City object to the List of cities
     * @param city
     *      The city object you would like to add
     * @throws IllegalArgumentException if the city is already in the list
     * */
    public void add(City city) {
        if (cities.contains(city)) {
            throw new IllegalArgumentException();
        }
        cities.add(city);
    }
}
