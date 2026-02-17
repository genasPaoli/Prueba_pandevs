package org.generation.pandevs.repository;

import org.generation.pandevs.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

@Repository
public interface UserRepository extends JpaRepository<User,Long> {
//@Query("SELECT u FROM User u WHERE u.username =? 1")


    User findByUsername(String username);
User findByEmail(String email);


}
