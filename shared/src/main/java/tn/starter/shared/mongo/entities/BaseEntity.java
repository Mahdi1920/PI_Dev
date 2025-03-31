package tn.starter.shared.mongo.entities;

import jakarta.persistence.Id;
import lombok.*;
import lombok.experimental.FieldDefaults;
import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.annotation.LastModifiedDate;
import java.io.Serializable;
import java.time.Instant;
import java.time.LocalDate;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE)
public class BaseEntity implements Serializable {
	@Id
	@Setter(AccessLevel.NONE)
	String id;

	@CreatedDate
	LocalDate createdAt;

	@LastModifiedDate
	LocalDate updatedAt;
}
