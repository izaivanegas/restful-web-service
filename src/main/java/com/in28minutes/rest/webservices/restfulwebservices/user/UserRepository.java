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
  

/**
 * Consulta nativa para obtener los posts de un usuario específico utilizando una proyección.
 * select p.id, p.description, p.user_id from user_details ud inner join post p on ud.id = p.user_id  where ud.id = 10001
 * select p.id, p.description, p.user_id, ud.name, ud.date_of_birth from user_details ud inner join post p on ud.id = p.user_id  where ud.id = 10001
 * @param userId
 * @return
 */
@Query(value = "select p.id, p.description, p.user_id, ud.name, ud.date_of_birth from user_details ud inner join post p on ud.id = p.user_id  where ud.id = :userId", nativeQuery = true)
List<PostWithUserDto> findByNameUsingNativeQuery2(Integer userId);
}
