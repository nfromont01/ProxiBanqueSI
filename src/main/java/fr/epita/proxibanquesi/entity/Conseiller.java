package fr.epita.proxibanquesi.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@NoArgsConstructor
@Data
public class Conseiller
{
    @Id
    @GeneratedValue
    private Long id;
}
