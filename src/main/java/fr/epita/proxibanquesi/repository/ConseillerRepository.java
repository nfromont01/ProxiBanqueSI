package fr.epita.proxibanquesi.repository;

import fr.epita.proxibanquesi.entity.Conseiller;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ConseillerRepository extends JpaRepository<Conseiller, Long> {
}
