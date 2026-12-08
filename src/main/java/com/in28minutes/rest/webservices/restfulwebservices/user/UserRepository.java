package com.in28minutes.rest.webservices.restfulwebservices.user;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.NativeQuery;
import org.springframework.data.jpa.repository.Query;


public interface UserRepository extends JpaRepository<User, Integer> { 

    
    @Query("SELECT p FROM Post p WHERE p.user.id = :userId")
    public List<Post> findPostsByUserId(Integer userId);
    

    @Query("select p from User u inner join Post p on u.id = p.user.id")
    public List<Post> findPostsByUserId2(Integer userId);

   
@NativeQuery(
    value = "select p.id, p.description, p.user_id from user_details ud inner join post p on ud.id = p.user_id  where ud.id = :userId",
    sqlResultSetMapping = "PostEntityMapping"
)
public List<Post> findByNameUsingNativeQuery(Integer userId);
  


@Query(value = "select p.id as id, p.description as description, p.user_id as userId " +
               "from user_details ud inner join post p on ud.id = p.user_id " +
               "where ud.id = :userId", nativeQuery = true)
List<PostProjection> findByNameUsingNativeQuery2(Integer userId);
}
