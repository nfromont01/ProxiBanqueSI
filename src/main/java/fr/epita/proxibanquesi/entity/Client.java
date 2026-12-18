package fr.epita.proxibanquesi.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.hibernate.annotations.SQLRestriction;

import java.util.Date;

@Entity
@SQLRestriction("deleted_at IS NULL")
@NoArgsConstructor
@Getter
@Setter
public class Client {
    @Id
    @GeneratedValue
    private Long id;

    @NotBlank(message = "Client's first name should not be null")
    private String first_name;

    @NotBlank(message = "Client's last name should not be null")
    private String last_name;

    private String address;

    private String postcode;

    private String city;

    private String phone_number;

    private Date deleted_at;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_conseiller", nullable = false)
    private Conseiller conseiller;

    public Client(String first_name, String last_name) {
        this.first_name = first_name;
        this.last_name = last_name;
    }
}
