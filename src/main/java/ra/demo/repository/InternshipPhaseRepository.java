package ra.demo.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import ra.demo.model.entity.InternshipPhase;

@Repository
public interface InternshipPhaseRepository extends JpaRepository<InternshipPhase, Long> {
    boolean existsByPhaseName(String phaseName);

    boolean existsByPhaseNameAndPhaseIdNot(String phaseName, Long phaseId);
}
