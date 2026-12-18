package fr.epita.proxibanquesi.repository;

import fr.epita.proxibanquesi.entity.Client;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ClientRepository extends JpaRepository<Client, Long> {

}
