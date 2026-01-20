package vn.cloudra.todolist.user.infra;

import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;
import vn.cloudra.todolist.user.domain.User;

public interface UserRepository extends JpaRepository<User, Long> {
    Optional<User> findByEmail(String email);
}
