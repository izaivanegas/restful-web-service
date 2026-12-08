package com.in28minutes.rest.webservices.restfulwebservices.filtering;

import org.springframework.web.bind.annotation.RestController;

import com.fasterxml.jackson.databind.ser.FilterProvider;
import com.fasterxml.jackson.databind.ser.impl.SimpleBeanPropertyFilter;
import com.fasterxml.jackson.databind.ser.impl.SimpleFilterProvider;

import org.springframework.http.converter.json.MappingJacksonValue;
import org.springframework.web.bind.annotation.GetMapping;

import java.util.Arrays;
import java.util.List;

@RestController
public class Filtering2Controller {
    

    
    @GetMapping("/filtering2")
    public MappingJacksonValue retrieveSomeBean() {
        Some2Bean some2Bean = new Some2Bean("value1", "value2", "value3");
        MappingJacksonValue mappingJacksonValue = new MappingJacksonValue(some2Bean);

        SimpleBeanPropertyFilter simpleBeanPropertyFilter = SimpleBeanPropertyFilter.filterOutAllExcept("field1", "field3");

        FilterProvider filterProvider = new SimpleFilterProvider().addFilter("SomeFilterBean", simpleBeanPropertyFilter);

        mappingJacksonValue.setFilters(filterProvider);

        return mappingJacksonValue;
    }   




}
