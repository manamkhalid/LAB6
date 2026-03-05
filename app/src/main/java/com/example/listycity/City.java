package com.example.listycity;

import java.util.Objects;

/**
 * A simple class representing a city and its province.
 */
public class City {

    /**
     * Stores the name of the city.
     */
    private String city;

    /**
     * Stores the province where the city is located.
     */
    private String province;

    /**
     * Constructs a City object with a city name and province.
     * @param city name of the city
     * @param province province where the city belongs
     */
    City(String city, String province){
        this.city = city;
        this.province = province;
    }

    /**
     * Retrieves the city name.
     * @return the name of the city
     */
    String getCityName(){
        return this.city;
    }

    /**
     * Retrieves the province name.
     * @return the name of the province
     */
    String getProvinceName(){
        return this.province;
    }

    /**
     * Compares this City object with another object to check equality.
     * Two cities are considered equal if both their city and province match.
     * @param o object being compared
     * @return true if both objects represent the same city
     */
    @Override
    public boolean equals(Object o){
        if(this == o) return true;
        if(!(o instanceof City)) return false;

        City other = (City) o;

        return city.equals(other.city) &&
                province.equals(other.province);
    }

    /**
     * Generates a hash value for this City object.
     * This ensures consistency when using collections like HashSet or HashMap.
     * @return computed hash code
     */
    @Override
    public int hashCode(){
        return Objects.hash(city, province);
    }
}