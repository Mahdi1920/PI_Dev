package tn.esprit.pi.sponsorms.entities;

import jakarta.validation.constraints.*;
import lombok.*;
import lombok.experimental.FieldDefaults;
import org.hibernate.validator.constraints.Length;
import org.springframework.data.mongodb.core.mapping.Document;
import tn.starter.shared.mongo.entities.BaseEntity;

@Document(collection = "notifications")
@Getter
@Setter
@ToString
@Builder
@NoArgsConstructor
@AllArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE)
public class Notification extends BaseEntity {
	@NotBlank(message = "Receiver user ID cannot be blank")
	String receiverUserId;

	@NotBlank(message = "Sender user ID cannot be blank")
	String senderUserId;

	@NotBlank(message = "Message cannot be blank")
	@Length(max = 500, message = "Message should not exceed 500 characters")
	String message;

	@NotNull(message = "Read status cannot be null")
	boolean read;
}