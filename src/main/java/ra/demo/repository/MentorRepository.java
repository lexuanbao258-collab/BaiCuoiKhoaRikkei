package ra.demo.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import ra.demo.model.entity.Mentor;

@Repository
public interface MentorRepository extends JpaRepository<Mentor, Long> {
}
