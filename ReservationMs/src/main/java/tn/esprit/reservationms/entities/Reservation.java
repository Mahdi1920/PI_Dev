package tn.esprit.reservationms.entities;

import jakarta.persistence.Entity;
import lombok.*;
import lombok.experimental.FieldDefaults;
import tn.starter.shared.jpa.entities.BaseEntity;

@Entity
@Getter
@Setter
@ToString
@Builder
@AllArgsConstructor
@NoArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE)
public class Reservation extends BaseEntity {
    String firstName;
    String lastName;
    String email;
    String username;
    String password;
    String phoneNumber;
    String address;
    String role;

}
