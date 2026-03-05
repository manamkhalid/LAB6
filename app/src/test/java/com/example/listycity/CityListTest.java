package com.example.listycity;

import org.junit.jupiter.api.Test;
import java.util.NoSuchElementException;
import static org.junit.jupiter.api.Assertions.*;

class CityListTest {

    private CityList createSampleList() {
        CityList list = new CityList();
        list.add(new City("Toronto", "Ontario"));
        return list;
    }

    @Test
    void hasCityReturnsTrueWhenCityExists() {
        CityList list = createSampleList();
        assertTrue(list.hasCity(new City("Toronto", "Ontario")));
    }

    @Test
    void hasCityReturnsFalseWhenCityDoesNotExist() {
        CityList list = createSampleList();
        assertFalse(list.hasCity(new City("Vancouver", "British Columbia")));
    }

    @Test
    void deletingExistingCityReducesCount() {
        CityList list = createSampleList();
        assertEquals(1, list.countCities());

        list.delete(new City("Toronto", "Ontario"));

        assertEquals(0, list.countCities());
        assertFalse(list.hasCity(new City("Toronto", "Ontario")));
    }

    @Test
    void deletingMissingCityThrowsException() {
        CityList list = createSampleList();
        assertThrows(NoSuchElementException.class, () ->
                list.delete(new City("Islamabad", "Federal Territory"))
        );
    }

    @Test
    void countCitiesUpdatesAfterAddingCity() {
        CityList list = createSampleList();
        assertEquals(1, list.countCities());

        list.add(new City("Calgary", "Alberta"));
        assertEquals(2, list.countCities());
    }
}