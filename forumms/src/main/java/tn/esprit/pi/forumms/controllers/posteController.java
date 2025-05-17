package tn.esprit.pi.forumms.controllers;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import tn.esprit.pi.forumms.entities.Post;
import tn.esprit.pi.forumms.entities.ReportType;
import tn.esprit.pi.forumms.servicesImpl.posteInterfaceImpl;
import tn.esprit.pi.forumms.servicesInterfaces.posteInterface;
import tn.starter.shared.common.dto.PosteDTO;
import tn.starter.shared.jpa.controllers.GenericController;

import java.util.List;
import java.util.Optional;

//@RequiredArgsConstructor
@RestController
@RequestMapping("api/posts")
@CrossOrigin(origins = "http://localhost:4200")
public class posteController
{

    private final posteInterfaceImpl postServiceImpl;

    public posteController(posteInterfaceImpl postServiceImpl) {
        this.postServiceImpl = postServiceImpl;
    }

    // Create a new Post
    @PostMapping
    public ResponseEntity<Post> createPost(@RequestBody Post post) {
        Post createdPost = postServiceImpl.createPost(post);
        return ResponseEntity.ok(createdPost);
    }

    // Get Post by ID
    @GetMapping("/{id}")
    public ResponseEntity<Post> getPostById(@PathVariable Long id) {
        Post post = postServiceImpl.getPostById(id);
        return ResponseEntity.ok(post);
    }

    // Get all Posts
    @GetMapping
    public ResponseEntity<List<Post>> getAllPosts() {
        List<Post> posts = postServiceImpl.getAllPosts();
        return ResponseEntity.ok(posts);
    }

    // Like a Post
    @PostMapping("/{id}/like")
    public ResponseEntity<Post> likePost(@PathVariable Long id) {
        Post post = postServiceImpl.likePost(id);
        return ResponseEntity.ok(post);
    }

    // Dislike a Post
    @PostMapping("/{id}/dislike")
    public ResponseEntity<Post> dislikePost(@PathVariable Long id) {
        Post post = postServiceImpl.dislikePost(id);
        return ResponseEntity.ok(post);
    }



    // Delete a Post
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletePost(@PathVariable Long id) {
        postServiceImpl.deletePost(id);
        return ResponseEntity.noContent().build();
    }

    // Upload Image to Post
    @PostMapping("/{id}/uploadImage")
    public ResponseEntity<String> uploadPostImage(@PathVariable Long id, @RequestParam("file") MultipartFile file) {
        String imageUrl = postServiceImpl.UplodePostImage(id, file);
        return ResponseEntity.ok(imageUrl);
    }

    // Delete Image from Post
    @DeleteMapping("/{id}/deleteImage")
    public ResponseEntity<String> deletePostImage(@PathVariable Long id) {
        postServiceImpl.deleteImageUploades(id);
        return ResponseEntity.ok("Image deleted successfully.");
    }

    // Update Image of Post
    @PutMapping("/{id}/updateImage")
    public ResponseEntity<String> updatePostImage(@PathVariable Long id, @RequestParam("file") MultipartFile file) {
        String imageUrl = postServiceImpl.updateImageUploades(id, file);
        return ResponseEntity.ok(imageUrl);
    }


    // Report a Post with ReportType
    @PostMapping("/{id}/report")
    public ResponseEntity<Post> reportPost(
            @PathVariable Long id,
            @RequestParam("reportType") ReportType reportType) {
        Post post = postServiceImpl.reportPost(id, reportType);
        return ResponseEntity.ok(post);
    }
    @PutMapping("/{id}")
    public ResponseEntity<Post> updatePost(
            @PathVariable Long id,
            @RequestBody Post updatedPost) {
        Post post = postServiceImpl.updatePost(id, updatedPost);
        return ResponseEntity.ok(post);
    }


}

