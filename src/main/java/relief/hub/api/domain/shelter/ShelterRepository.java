package relief.hub.api.domain.shelter;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface ShelterRepository extends JpaRepository<Shelter, Long> {

    Page<Shelter> findAllByActiveTrue(Pageable pagniation);

    Optional<Shelter> findByIdAndActiveTrue(Long id);
}
