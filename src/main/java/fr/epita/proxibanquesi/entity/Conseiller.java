package fr.epita.proxibanquesi.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.hibernate.annotations.SQLRestriction;

import java.util.HashSet;
import java.util.Set;

@Entity
@NoArgsConstructor
@Getter
@Setter
public class Conseiller
{
    @Id
    @GeneratedValue
    private Long id;

    @OneToMany(
            mappedBy = "conseiller"
    )
    @SQLRestriction("deleted_at IS NULL")
    private Set<Client> clients = new HashSet<>();

    public void addClient(Client entity) {
        clients.add(entity);
        entity.setConseiller(this);
    }

    public void removeClient(Client entity) {
        clients.remove(entity);
        entity.setConseiller(null);
    }
}
