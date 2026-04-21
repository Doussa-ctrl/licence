package memoire.licence.Repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import memoire.licence.model.User;

public interface UserRepository extends JpaRepository<User, Long> {
    List<User> findByRole(String role);
     User findByUsername(String username);
}