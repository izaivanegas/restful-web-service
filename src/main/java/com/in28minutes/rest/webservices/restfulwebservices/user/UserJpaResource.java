package com.in28minutes.rest.webservices.restfulwebservices.user;


import java.net.URI;
import java.util.Arrays;
import java.util.List;
import java.util.Optional;

import org.springframework.hateoas.EntityModel;
import org.springframework.hateoas.server.mvc.WebMvcLinkBuilder;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import jakarta.validation.Valid;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.RequestParam;




@RestController 
@Slf4j 
public class UserJpaResource {


    private final UserRepository userRepository;
    private final PostRepository postRepository;

    public UserJpaResource(UserRepository userRepository, PostRepository postRepository) {
        this.userRepository = userRepository;
        this.postRepository = postRepository;
    }
  
    @GetMapping("/jpa/users")
    public List<User> retrieveAllUsers(){
        return userRepository.findAll();
    }



    @GetMapping("/jpa/users/{id}")
    public EntityModel<User> retrieveUser(@PathVariable("id") Integer id){      
        log.info("update user");  
        Optional<User> user = userRepository.findById(id);
       if(!user.isPresent())
        throw new UserNotFoundException("El usuario con el id "+id+" no fue encotrado"); 
       EntityModel<User> entityModel = EntityModel.of(user.get());
       
       WebMvcLinkBuilder link 
       = WebMvcLinkBuilder.linkTo(WebMvcLinkBuilder.methodOn(this.getClass()).retrieveAllUsers());
        entityModel.add(link.withRel("all-users"));
       return entityModel;
    
    }

    //Post
    @PostMapping("/jpa/users")
    public ResponseEntity<User> createUser(@Valid @RequestBody User user){    
        log.info("nombre: " + user.getName());
        log.info("fecha de nacimiento: " + user.getDateOfBirth());
     userRepository.save(user);
     // Url del usuario creado
     URI location = ServletUriComponentsBuilder.fromCurrentRequest()
             .path("/{id}")
             .buildAndExpand(user.getId())
             .toUri();
      return ResponseEntity.created(location).build();
    }

    @DeleteMapping ("/jpa/users/{id}")
    public void deleteUser(@PathVariable ("id") Integer id){
        User user = userRepository.findById(id).orElse(null);
        if(user==null)
         throw new UserNotFoundException("El usuario con el id "+id+" no fue encotrado"); 
        userRepository.delete(user); 
    }



    @GetMapping ("/jpa/users/{id}/postsNative")
    public List<Post> getPostsFromUser(@PathVariable ("id") Integer id){
        List<PostWithUserDto> posts = userRepository.findByNameUsingNativeQuery2(id);
        posts.stream().forEach(post -> {
           System.out.println("Informacion: " + post);
        });
        return Arrays.asList(new Post());
    }

    @GetMapping("/jpa/users/{id}/posts")
    public List<Post> getMethodName(@PathVariable("id") Integer id) {


        Optional<User> user = userRepository.findById(id);
        if(!user.isPresent())
            throw new UserNotFoundException("El usuario con el id "+id+" no fue encotrado");

        List<Post> posts = userRepository.findPostsByUserId(user.get().getId());
        
        return posts;
    }
    

    @PostMapping("/jpa/users/{id}/posts")
    public ResponseEntity<User> createPost(@PathVariable("id") Integer id, @Valid @RequestBody Post post){  
        Optional<User> foundedUser = userRepository.findById(id);

        if(!foundedUser.isPresent())
            throw new UserNotFoundException("El usuario con el id "+id+" no fue encotrado");

        post.setUser(foundedUser.get());
        
        Post savedPost = postRepository.save(post);

     // Url del usuario creado
     URI location = ServletUriComponentsBuilder.fromCurrentRequest()
             .path("/{id}")
             .buildAndExpand(savedPost.getId())
             .toUri();
      return ResponseEntity.created(location).build();
    }
}
