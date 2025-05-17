package tn.esprit.pi.forumms.servicesImpl;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;
import tn.esprit.pi.forumms.entities.Post;
import tn.esprit.pi.forumms.entities.ReportType;
import tn.esprit.pi.forumms.repositories.commentaireRepository;
import tn.esprit.pi.forumms.repositories.posteRepository;
import tn.esprit.pi.forumms.servicesInterfaces.posteInterface;
import tn.starter.shared.common.dto.PosteDTO;
import tn.starter.shared.jpa.services.IGenericServiceImpl;
import com.cloudinary.Cloudinary;
import com.cloudinary.utils.ObjectUtils;

import java.io.IOException;
import java.util.List;
import java.util.Map;
import java.util.Optional;

@Service
//@RequiredArgsConstructor
//@Slf4j
public class posteInterfaceImpl implements posteInterface {
    private final posteRepository posteRepository;
    private final commentaireRepository commentaireRepository;
    private final Cloudinary cloudinary;

    public posteInterfaceImpl(posteRepository postRepository, commentaireRepository commentaireRepository, Cloudinary cloudinary) {
        this.posteRepository = postRepository;
        this.commentaireRepository = commentaireRepository;
        this.cloudinary = cloudinary;
    }
    @Override
    public Post createPost(Post post) {
        return posteRepository.save(post);
    }

    @Override
    public Post getPostById(Long id) {
        return posteRepository.findById(id).orElseThrow(() -> new RuntimeException("Poste n'existe pas"));
    }
    @Override
    public List<Post> getAllPosts() {
        return posteRepository.findAll();
    }

    @Override
    public Post likePost(Long postId) {
        Post post = getPostById(postId);
        post.setLikes(post.getLikes() + 1);
        return posteRepository.save(post);
    }

    @Override
    public Post dislikePost(Long postId) {
        Post post = getPostById(postId);
        post.setDislikes(post.getDislikes() + 1);
        return posteRepository.save(post);
    }




    @Override
    @Transactional
    public void deletePost(Long id) {
        Post post = posteRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Poste n'existe pas"));

        post.getCommentaires().forEach(comment -> comment.setPost(null));
        post.getCommentaires().clear();

        posteRepository.delete(post);
    }



    @Override
    public String UplodePostImage(Long postId, MultipartFile file) {
        Optional<Post> optionalPost = posteRepository.findById(postId);
        if (optionalPost.isPresent()) {
            Post post = optionalPost.get();
            try {
                Map uploadResult = cloudinary.uploader().upload(file.getBytes(), ObjectUtils.emptyMap());
                post.setImageUrl(uploadResult.get("url").toString());
                posteRepository.save(post);
                return post.getImageUrl();
            } catch (IOException e) {
                e.printStackTrace();
                return null;
            }
        } else {
            return "Poste n'existe pas";
        }
    }

    @Override
    public String deleteImageUploades(Long postId) {
        posteRepository.findById(postId).ifPresent(post -> {
            try {
                if (post.getImageUrl() != null) {
                    String publicId = post.getImageUrl().substring(post.getImageUrl().lastIndexOf("/") + 1).split("\\.")[0];
                    cloudinary.uploader().destroy(publicId, ObjectUtils.emptyMap());
                    post.setImageUrl(null);
                    posteRepository.save(post);
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        });
        return null;
    }


    @Override
    public String updateImageUploades(Long postId, MultipartFile newFile) {
        deleteImageUploades(postId);
        return UplodePostImage(postId, newFile);
    }
    @Override
    public Post reportPost(Long postId, ReportType reportType) {
        Post post = getPostById(postId);
        post.getReports().add(reportType);
        return posteRepository.save(post);
    }

    @Override
    public Post updatePost(Long postId, Post updatedPost) {
        Post post = getPostById(postId);

        post.setTitle(updatedPost.getTitle());
        post.setContent(updatedPost.getContent());
        post.setImageUrl(updatedPost.getImageUrl());
        return posteRepository.save(post);
    }
}

