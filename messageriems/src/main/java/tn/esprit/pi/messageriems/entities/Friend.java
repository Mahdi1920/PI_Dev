package tn.esprit.pi.messageriems.entities;

import java.time.LocalDateTime;

import org.antlr.v4.runtime.misc.NotNull;

import java.sql.Date;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "friends")
@Getter
@Setter
public class Friend {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long id;

    @NotNull
    @ManyToOne
    @JoinColumn(name = "user_id", nullable = false)
    private User user;

    @NotNull
    @ManyToOne
    @JoinColumn(name = "friend_id", nullable = false)
    private User friend;

    @Column(name = "created_at")
    private LocalDateTime createdAt;

    private Date updatedAt;

    @Override
    public String toString() {
        return "Friend{id=" + id + ", user=" + (user != null ? user.getId() : null) +
                ", friend=" + (friend != null ? friend.getId() : null) + "}";
    }
}
