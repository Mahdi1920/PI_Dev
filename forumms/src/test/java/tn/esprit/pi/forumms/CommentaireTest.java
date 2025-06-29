package test.java.tn.esprit.pi.forumms;

import com.cloudinary.Cloudinary;
import com.cloudinary.utils.ObjectUtils;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.*;
import org.springframework.mock.web.MockMultipartFile;
import tn.esprit.pi.forumms.entities.Commentaire;
import tn.esprit.pi.forumms.entities.Post;
import tn.esprit.pi.forumms.repositories.commentaireRepository;
import tn.esprit.pi.forumms.repositories.posteRepository;

import java.io.IOException;
import java.util.*;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class CommentaireTest {

    @Mock
    private commentaireRepository commentaireRepository;

    @Mock
    private posteRepository posteRepository;

    @Mock
    private Cloudinary cloudinary;

    @InjectMocks
    private commentaireInterfaceImpl commentaireService;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
    }

    @Test
    void testAddCommentaireToPost() {
        Post post = new Post();
        post.setId(1L);

        Commentaire commentaire = new Commentaire();
        commentaire.setContenu("Test comment");

        when(posteRepository.findById(1L)).thenReturn(Optional.of(post));
        when(commentaireRepository.save(any(Commentaire.class))).thenReturn(commentaire);

        Commentaire saved = commentaireService.addCommentaireToPost(1L, commentaire);

        assertEquals("Test comment", saved.getContenu());
        verify(commentaireRepository).save(commentaire);
    }

    @Test
    void testAddCommentaireToNonExistentPost() {
        when(posteRepository.findById(anyLong())).thenReturn(Optional.empty());
        assertThrows(RuntimeException.class, () -> commentaireService.addCommentaireToPost(1L, new Commentaire()));
    }

    @Test
    void testGetCommentairesByPostId() {
        List<Commentaire> commentaires = new ArrayList<>();
        commentaires.add(new Commentaire());
        when(commentaireRepository.findByPostId(1L)).thenReturn(commentaires);

        List<Commentaire> result = commentaireService.getCommentairesByPostId(1L);
        assertEquals(1, result.size());
    }

    @Test
    void testDeleteCommentaireWithImage() throws Exception {
        Commentaire commentaire = new Commentaire();
        commentaire.setId(1L);
        commentaire.setImageUrl("http://res.cloudinary.com/img123.jpg");

        when(commentaireRepository.findById(1L)).thenReturn(Optional.of(commentaire));

        commentaireService.deleteCommentaire(1L);

        verify(cloudinary.uploader()).destroy(anyString(), eq(ObjectUtils.emptyMap()));
        verify(commentaireRepository).deleteById(1L);
    }

    @Test
    void testUpdateCommentaire() {
        Commentaire existing = new Commentaire();
        existing.setId(1L);
        existing.setContenu("Old");

        Commentaire updated = new Commentaire();
        updated.setContenu("New content");

        when(commentaireRepository.findById(1L)).thenReturn(Optional.of(existing));
        when(commentaireRepository.save(existing)).thenReturn(existing);

        Commentaire result = commentaireService.updateCommentaire(1L, updated);
        assertEquals("New content", result.getContenu());
    }

    @Test
    void testUploadCommentaireImage() throws IOException {
        Commentaire commentaire = new Commentaire();
        commentaire.setId(1L);

        byte[] image = "fake image".getBytes();
        MockMultipartFile file = new MockMultipartFile("image", "image.jpg", "image/jpeg", image);

        Map<String, String> result = new HashMap<>();
        result.put("url", "http://res.cloudinary.com/image123.jpg");

        when(commentaireRepository.findById(1L)).thenReturn(Optional.of(commentaire));
        when(cloudinary.uploader().upload(any(), eq(ObjectUtils.emptyMap()))).thenReturn(result);
        when(commentaireRepository.save(any(Commentaire.class))).thenReturn(commentaire);

        String url = commentaireService.uploadCommentaireImage(1L, file);
        assertEquals("http://res.cloudinary.com/image123.jpg", url);
    }

    @Test
    void testDeleteCommentaireImage() throws Exception {
        Commentaire commentaire = new Commentaire();
        commentaire.setId(1L);
        commentaire.setImageUrl("http://res.cloudinary.com/imageToDelete.jpg");

        when(commentaireRepository.findById(1L)).thenReturn(Optional.of(commentaire));

        commentaireService.deleteCommentaireImage(1L);

        verify(cloudinary.uploader()).destroy(anyString(), eq(ObjectUtils.emptyMap()));
        verify(commentaireRepository).save(commentaire);
        assertNull(commentaire.getImageUrl());
    }

    @Test
    void testUpdateCommentaireImage() throws IOException {
        Commentaire commentaire = new Commentaire();
        commentaire.setId(1L);
        commentaire.setImageUrl("http://res.cloudinary.com/oldImage.jpg");

        byte[] newImg = "new image".getBytes();
        MockMultipartFile newFile = new MockMultipartFile("image", "new.jpg", "image/jpeg", newImg);

        Map<String, String> uploadResult = new HashMap<>();
        uploadResult.put("url", "http://res.cloudinary.com/newImage.jpg");

        when(commentaireRepository.findById(1L)).thenReturn(Optional.of(commentaire));
        when(cloudinary.uploader().upload(any(), eq(ObjectUtils.emptyMap()))).thenReturn(uploadResult);

        String newUrl = commentaireService.updateCommentaireImage(1L, newFile);
        assertEquals("http://res.cloudinary.com/newImage.jpg", newUrl);
    }
}
