package fr.epita.proxibanquesi.entity;

import com.fasterxml.jackson.annotation.JsonBackReference;
import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.HashSet;
import java.util.Set;

@Entity
@NoArgsConstructor
@Data
public class Conseiller
{
    @Id
    @GeneratedValue
    private Long id;

    @OneToMany(
            mappedBy = "conseiller"
    )
    private Set<Client> clients = new HashSet<>();


    // update from inverse end
    public void addClient(Client entity) {
        clients.add(entity);
        //entity.getConseiller().add(this);
    }
}

