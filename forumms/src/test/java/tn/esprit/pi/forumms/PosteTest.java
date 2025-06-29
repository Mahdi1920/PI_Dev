package tn.esprit.pi.forumms;

import com.cloudinary.Cloudinary;
import com.cloudinary.utils.ObjectUtils;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.*;
import org.springframework.mock.web.MockMultipartFile;
import tn.esprit.pi.forumms.entities.Post;
import tn.esprit.pi.forumms.entities.ReportType;
import tn.esprit.pi.forumms.repositories.commentaireRepository;
import tn.esprit.pi.forumms.repositories.posteRepository;
import tn.esprit.pi.forumms.servicesImpl.posteInterfaceImpl;

import java.io.IOException;
import java.util.*;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class PosteTest {

    @Mock
    private posteRepository posteRepository;

    @Mock
    private commentaireRepository commentaireRepository;

    @Mock
    private Cloudinary cloudinary;

    @InjectMocks
    private posteInterfaceImpl posteService;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
    }

    @Test
    void testCreatePost() {
        Post post = new Post();
        post.setTitle("Test Title");

        when(posteRepository.save(post)).thenReturn(post);

        Post saved = posteService.createPost(post);

        assertNotNull(saved);
        assertEquals("Test Title", saved.getTitle());
    }

    @Test
    void testGetPostById_found() {
        Post post = new Post();
        post.setId(1L);
        when(posteRepository.findById(1L)).thenReturn(Optional.of(post));

        Post result = posteService.getPostById(1L);
        assertEquals(1L, result.getId());
    }

    @Test
    void testGetPostById_notFound() {
        when(posteRepository.findById(1L)).thenReturn(Optional.empty());
        assertThrows(RuntimeException.class, () -> posteService.getPostById(1L));
    }

    @Test
    void testLikePost() {
        Post post = new Post();
        post.setId(1L);
        post.setLikes(5);
        when(posteRepository.findById(1L)).thenReturn(Optional.of(post));
        when(posteRepository.save(any(Post.class))).thenReturn(post);

        Post liked = posteService.likePost(1L);
        assertEquals(6, liked.getLikes());
    }

    @Test
    void testDislikePost() {
        Post post = new Post();
        post.setId(1L);
        post.setDislikes(3);
        when(posteRepository.findById(1L)).thenReturn(Optional.of(post));
        when(posteRepository.save(any(Post.class))).thenReturn(post);

        Post disliked = posteService.dislikePost(1L);
        assertEquals(4, disliked.getDislikes());
    }

    @Test
    void testReportPost() {
        Post post = new Post();
        post.setId(1L);
        when(posteRepository.findById(1L)).thenReturn(Optional.of(post));
        when(posteRepository.save(post)).thenReturn(post);

        Post reported = posteService.reportPost(1L, ReportType.SPAM);
        assertTrue(reported.getReports().contains(ReportType.SPAM));
    }

    @Test
    void testUpdatePost() {
        Post existingPost = new Post();
        existingPost.setId(1L);

        Post updated = new Post();
        updated.setTitle("new title");
        updated.setContent("new content");
        updated.setImageUrl("new.jpg");

        when(posteRepository.findById(1L)).thenReturn(Optional.of(existingPost));
        when(posteRepository.save(existingPost)).thenReturn(existingPost);

        Post result = posteService.updatePost(1L, updated);

        assertEquals("new title", result.getTitle());
        assertEquals("new content", result.getContent());
        assertEquals("new.jpg", result.getImageUrl());
    }

}
