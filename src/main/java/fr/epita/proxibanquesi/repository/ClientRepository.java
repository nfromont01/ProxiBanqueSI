package fr.epita.proxibanquesi.repository;

import fr.epita.proxibanquesi.entity.Client;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

public interface ClientRepository extends JpaRepository<Client, Long> {
    @Query(value = "SELECT COUNT(*) FROM client WHERE id_conseiller = ?1", nativeQuery = true)
    long countAllIncludingDeletedByConseillerId(Long conseillerId);
}
