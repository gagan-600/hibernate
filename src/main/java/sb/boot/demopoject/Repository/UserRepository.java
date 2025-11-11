package sb.boot.demopoject.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import sb.boot.demopoject.entity.User;

public interface UserRepository extends JpaRepository<User, Long> {
}
