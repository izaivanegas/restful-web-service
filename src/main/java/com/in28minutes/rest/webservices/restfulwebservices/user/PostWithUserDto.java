package com.in28minutes.rest.webservices.restfulwebservices.user;

import java.time.LocalDate;

public class PostWithUserDto {
    private final Integer id;
    private final String description;
    private final Integer userId;
    private final String name;
    private final LocalDate dateOfBirth;



    public PostWithUserDto(Integer id, String description, Integer userId, String name, LocalDate dateOfBirth) {
        this.id = id;
        this.description = description;
        this.userId = userId;
        this.name = name;
        this.dateOfBirth = dateOfBirth;
    }



    public Integer getId() {
        return id;
    }



    public String getDescription() {
        return description;
    }



    public Integer getUserId() {
        return userId;
    }



    public String getName() {
        return name;
    }



    public LocalDate getDateOfBirth() {
        return dateOfBirth;
    }



    @Override
    public String toString() {
        return "PostWithUserDto [id=" + id + ", description=" + description + ", userId=" + userId + ", name=" + name
                + ", dateOfBirth=" + dateOfBirth + "]";
    }


    

    

}
