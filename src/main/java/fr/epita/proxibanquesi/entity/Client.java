package fr.epita.proxibanquesi.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Positive;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.RequiredArgsConstructor;

import java.util.Date;

@Entity
@NoArgsConstructor
@Data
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

    public Client(String first_name, String last_name) {
        this.first_name = first_name;
        this.last_name = last_name;
    }
}
