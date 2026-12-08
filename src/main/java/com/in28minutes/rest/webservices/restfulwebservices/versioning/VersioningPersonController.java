package com.in28minutes.rest.webservices.restfulwebservices.versioning;

import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;


@RestController
public class VersioningPersonController {

    @GetMapping("/v1/person")
    public PersonV1 getFirstVersionOfPerson(){
        return new PersonV1("Bob Charlie");
    }

    @GetMapping("/v2/person")
    public PersonV2 getSecondVersionOfPerson(){
        return new PersonV2(new Name("Bob", "Charlie"));    
    }


    @GetMapping(path="/person", params = "version=1")
    public PersonV1 getSecondVersionOfPersonRequestparams(){
        return new PersonV1("Bob Charlie");
    }
 @GetMapping(path="/person", params = "version=2")
    public PersonV2 getSecondVersionOfPersonRequestparams2(){
        return new PersonV2(new Name("Bob", "Charlie"));    
    }






    @GetMapping(path="/person/header", headers = "X-API-VERSION=1")
    public PersonV1 getSecondVersionOfPersonHeaders(){
        return new PersonV1("Bob Charlie");
    }

    @GetMapping(path="/person/header", headers = "X-API-VERSION=2")
    public PersonV2 getSecondVersionOfPersonHeaders2(){
        return new PersonV2(new Name("Bob", "Charlie"));    
    }







    @GetMapping(path="/person/accept", produces = "application/vnd.company.app-v1+json")
    public PersonV1 getSecondVersionOfPersonProduces(){
        return new PersonV1("Bob Charlie");
    }

     @GetMapping(path="/person/accept", produces = "application/vnd.company.app-v2+json")
    public PersonV2 getSecondVersionOfPersonProduces2(){
        return new PersonV2(new Name("Bob", "Charlie"));    
    }


}
