package ma.fstt.gestionprofils.repositories;

import ma.fstt.gestionprofils.entities.Profile;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

public interface ProfileRepository extends JpaRepository<Profile, Long> {
    Optional<Profile> findByCode(String code);
}