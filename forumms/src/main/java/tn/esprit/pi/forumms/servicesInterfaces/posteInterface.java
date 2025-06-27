package tn.esprit.pi.forumms.servicesInterfaces;
import tn.esprit.pi.forumms.entities.Post;
import tn.starter.shared.common.dto.PosteDTO;
import tn.starter.shared.jpa.services.IGenericService;
import tn.esprit.pi.forumms.entities.ReportType;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;
import java.util.Optional;

public interface posteInterface {
    Post createPost(Post post);
    Post getPostById(Long id);
    List<Post> getAllPosts();
    Post likePost(Long postId);
    Post dislikePost(Long postId);
    void deletePost(Long id);
    public String UplodePostImage(Long postId, MultipartFile File);

    public String deleteImageUploades(Long postId);

    public String updateImageUploades(Long postId, MultipartFile newFile);
    Post reportPost(Long postId, ReportType reportType);
    Post updatePost(Long postId, Post updatedPost);

}
