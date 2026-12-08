package com.in28minutes.rest.webservices.restfulwebservices.user;

import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;
import jakarta.validation.Valid;
import java.net.URI;
import java.util.List;
import org.springframework.hateoas.EntityModel;
import org.springframework.hateoas.server.mvc.WebMvcLinkBuilder;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.PostMapping;

import static org.springframework.hateoas.server.mvc.WebMvcLinkBuilder.*;
 


@RestController 
public class UserResource {
    
    private final UserDaoService userDaoService;

    public UserResource(UserDaoService userDaoService) {
        this.userDaoService = userDaoService;
    }
  
    @GetMapping("/users")
    public List<User> retrieveAllUsers(){
        return userDaoService.findAll();
    }


    //http://localhost:8080/users
    //EntityModel
    //WebMvcLinkBuilder


    @GetMapping("/users/{id}")
    public EntityModel<User> retrieveUser(@PathVariable("id") Integer id){        
        User user = userDaoService.findUser(id);
       if(user==null)
        throw new UserNotFoundException("El usuario con el id "+id+" no fue encotrado"); 
       
       EntityModel<User> entityModel = EntityModel.of(user);
       
       WebMvcLinkBuilder link 
       = WebMvcLinkBuilder.linkTo(WebMvcLinkBuilder.methodOn(this.getClass()).retrieveAllUsers());
        entityModel.add(link.withRel("all-users"));
       return entityModel;
    
    }
    
    //Post
    @PostMapping("/users/add")
    public ResponseEntity<User> createUser(@Valid @RequestBody User user){    
     userDaoService.createUser(user);
     // Url del usuario creado
     URI location = ServletUriComponentsBuilder.fromCurrentRequest()
             .path("/{id}")
             .buildAndExpand(user.getId())
             .toUri();
      return ResponseEntity.created(location).build();
    }

    @DeleteMapping ("/users/{id}")
    public void deleteUser(@PathVariable ("id") Integer id){
        User user = userDaoService.findUser(id);
        if(user==null)
         throw new UserNotFoundException("El usuario con el id "+id+" no fue encotrado"); 
        userDaoService.deleteUser(user.getId()); 
    }




    
}
