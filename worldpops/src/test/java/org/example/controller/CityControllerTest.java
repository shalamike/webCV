package org.example.controller;

import jakarta.persistence.*;
import org.example.model.entities.City;
import org.example.model.entities.Country;
import org.example.service.CityService;
import org.example.model.repositories.CountryRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.test.web.servlet.MockMvc;

import java.util.List;
import java.util.Optional;

import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(CityController.class)
public class CityControllerTest {

    @Autowired
    MockMvc mockMvc;

    @MockBean
    private CityService cityService;

    @MockBean
    private CountryRepository countryRepository;


    private List<City> mockCities;

    @BeforeEach
    public void setup(){

        //creating the mocked country
        Country mockCountry =  Mockito.mock(Country.class);

        String mockCountryCode = "ABC";
        String mockCountryName = "testCountry1";
        String mockCountryRegion = "testRegion";
        String mockCountryContinent = "testContinent";
        float mockCountrySurfaceArea = 12345f;
        Integer mockCountryIndepYear = 1232;
        Integer mockCountryPopulation = 123456;
        Float mockCountryLifeExpectancy;
        Double mockCountryGnp = 12314234242.343;
        Double mockCountryGnpOld = 346457467.234;
        String mockCountryLocalName = "testingCountry";
        String mockCountryGovernmentForm = "dictatorship";
        String mockCountryHeadOfState = "testDictator";
        Integer mockCountryCapital = 94233434;

        //creating the first mocked city
        City mockCity1 = Mockito.mock(City.class);
        //defining the cities parameters
        Long mockCityId = 1L;
        String mockCityName = "testCity1";
        String mockDistrict = "testDistrict";
        Integer mockPopulation = 12345;

        //mocking the parameters whenever an api request is tested
        when(mockCity1.getId()).thenReturn(mockCityId);
        when(mockCity1.getName()).thenReturn(mockCityName);
        when(mockCity1.getDistrict()).thenReturn(mockDistrict);
        when(mockCity1.getPopulation()).thenReturn(mockPopulation);
        when(mockCity1.getCountry()).thenReturn(mockCountry);

        //creating the second mocked city
        City mockCity2 = Mockito.mock(City.class);

        //parametrising and mocking mock city 2 (using the same district and country as mock city 1)
        when(mockCity2.getId()).thenReturn(2L);
        when(mockCity2.getName()).thenReturn("mockCity2");
        when(mockCity2.getDistrict()).thenReturn(mockDistrict);
        when(mockCity2.getPopulation()).thenReturn(5678);
        when(mockCity2.getCountry()).thenReturn(mockCountry);

        mockCities = List.of(mockCity1, mockCity2);
    }

    @Test
    public void getCitiesByCountryCodeTest() throws Exception {
        // Arrange
        String countryCode = "ABC";

        //what our request should return when mocked. in this case it should return an optional of a list of cities
        //i.e when the method is called, return an optional containing a list of mocked cities instead of the calling the actuall method
        doReturn(Optional.of(mockCities))//defines what type the method should return
                .when(cityService)// specifies which mocked object we would like to return
                .getCitiesByCountryCode(countryCode);

        // Act
        mockMvc.perform(get("/api/cities/country/ABC",
                        countryCode))
                //Assert
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.length()").value(2))
                .andExpect(jsonPath("$[0].id").value(1))
                .andExpect(jsonPath("$[0].name").value("testCity1"))
                .andExpect(jsonPath("$[0].district").value("testDistrict"))
                .andExpect(jsonPath("$[0].population").value(12345))
                .andExpect(jsonPath("$[1].id").value(2))
                .andExpect(jsonPath("$[1].name").value("mockCity2"))
                .andExpect(jsonPath("$[1].population").value(5678));

        // Verify
        verify(cityService, times(1)) //checks how many times a particular method has been called
                .getCitiesByCountryCode(countryCode); //checks which method and argument we want mockito to verify
    }

}
