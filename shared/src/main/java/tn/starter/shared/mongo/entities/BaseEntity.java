package tn.starter.shared.mongo.entities;

import jakarta.persistence.Id;
import lombok.*;
import lombok.experimental.FieldDefaults;
import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.annotation.LastModifiedDate;
import org.springframework.format.annotation.DateTimeFormat;

import java.io.Serializable;
import java.time.Instant;
import java.time.LocalDate;
import java.time.LocalDateTime;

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
	@DateTimeFormat(iso = DateTimeFormat.ISO.DATE)
	LocalDate createdAt;

	@LastModifiedDate
	@DateTimeFormat(iso = DateTimeFormat.ISO.DATE)
	LocalDate updatedAt;
}
