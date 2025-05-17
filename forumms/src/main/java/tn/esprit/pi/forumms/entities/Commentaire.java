package tn.esprit.pi.forumms.entities;
import com.fasterxml.jackson.annotation.JsonBackReference;
import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.*;
import lombok.experimental.FieldDefaults;
import tn.starter.shared.jpa.entities.BaseEntity;

@Builder
@Entity
@Getter
@ToString
@AllArgsConstructor
@NoArgsConstructor
@Setter
@FieldDefaults(level = AccessLevel.PRIVATE)
public class Commentaire {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
private Long id;

@Column(name = "user_id", nullable = false)
private String userId;

public String getUserId() {
    return userId;
}

public void setUserId(String userId) {
    this.userId = userId;
}

@Column(nullable = false)
private String contenu;

@Column
private String imageUrl;
private String username;

public String getUsername() {
    return username;
}

public void setUsername(String username) {
    this.username = username;
}

@Column(nullable = false)
private Integer likes = 0;

@Column(nullable = false)
private Integer dislikes = 0;

@ManyToOne(fetch = FetchType.LAZY)
@JsonIgnore
@JoinColumn(name = "post_id", nullable = false)
private Post post;

// Getters and Setters
public Long getId() {
    return id;
}

public void setId(Long id) {
    this.id = id;
}



public String getContenu() {
    return contenu;
}

public void setContenu(String contenu) {
    this.contenu = contenu;
}

public String getImageUrl() {
    return imageUrl;
}

public void setImageUrl(String imageUrl) {
    this.imageUrl = imageUrl;
}

public Integer getLikes() {
    return likes;
}

public void setLikes(Integer likes) {
    this.likes = likes;
}

public Integer getDislikes() {
    return dislikes;
}

public void setDislikes(Integer dislikes) {
    this.dislikes = dislikes;
}

public Post getPost() {
    return post;
}

public void setPost(Post poste) {
    this.post = poste;
}
}