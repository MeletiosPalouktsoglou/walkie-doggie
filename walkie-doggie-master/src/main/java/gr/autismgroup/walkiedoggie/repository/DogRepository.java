package gr.autismgroup.walkiedoggie.repository;

import gr.autismgroup.walkiedoggie.models.Dog;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface DogRepository extends JpaRepository<Dog, Long> {
}
