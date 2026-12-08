package com.in28minutes.rest.webservices.restfulwebservices.user;

import org.springframework.stereotype.Component;



import java.util.ArrayList;
import java.util.List;
import java.util.function.Predicate;
import java.time.LocalDate;

@Component
public class UserDaoService {
    //JPA/Hibernate -> Database
    private static List<User> users = new ArrayList<>();
    private static int usersCount = 3;

    static{
        users.add(new User(1,"Izai", LocalDate.now().minusYears(40)));
        users.add(new User(2,"Emily", LocalDate.now().minusYears(6)));
        users.add(new User(3,"Alejandra", LocalDate.now().minusYears(35)));
    }


//findAll
public List<User> findAll(){
    return users;
}

//Busca a un usuario en la lista creada
public User findUser(int id){
        Predicate<? super User> predicate = user -> user.getId().equals(id);
    return users.stream().filter(predicate).findFirst().orElse(null);
}


public User createUser(User user) {
    if(user != null && user.getId() != null){
        user.setId(++usersCount);
        System.out.println("User:"+user);

        users.add(user);
    }
    return user;
}

public void deleteUser(Integer id){
    Predicate<? super User> predicate = user -> user.getId().equals(id);
    users.removeIf(predicate);
    System.out.println("User deleted:"+users);
}


public static List<User> getUsers() {
    return users;
}

public static void setUsers(List<User> users) {
    UserDaoService.users = users;
}


}
