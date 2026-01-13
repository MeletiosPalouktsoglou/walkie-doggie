package gr.autismgroup.walkiedoggie.repository;

import gr.autismgroup.walkiedoggie.models.Owner;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface OwnerRepository extends JpaRepository<Owner, Long> {
}
