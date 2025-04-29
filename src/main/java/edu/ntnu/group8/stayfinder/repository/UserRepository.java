package edu.ntnu.group8.stayfinder.repository;

import edu.ntnu.group8.stayfinder.entity.User;
import java.util.List;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepository extends JpaRepository<User, Integer> {

  Optional<User> findByEmail(String username);



}
