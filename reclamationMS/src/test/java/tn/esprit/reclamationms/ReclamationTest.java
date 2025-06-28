package tn.esprit.reclamationms;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import tn.esprit.reclamationms.services.IReclamationInterface;
import tn.starter.shared.common.dto.ReclamationDTO;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;



public class ReclamationTest {

    private IReclamationInterface reclamationService;

    @BeforeEach
    void setUp() {
        reclamationService = Mockito.mock(IReclamationInterface.class);
    }

    @Test
    void testAddWithEmail() {
        // Arrange
        ReclamationDTO inputDto = new ReclamationDTO(null, "user123", "John Doe", "Test content");
        ReclamationDTO savedDto = new ReclamationDTO("1", "user123", "John Doe", "Test content");

        when(reclamationService.addWithEmail(inputDto)).thenReturn(savedDto);

        // Act
        ReclamationDTO result = reclamationService.addWithEmail(inputDto);

        // Assert
        assertNotNull(result);
        assertEquals("1", result.id());
        assertEquals("user123", result.userid());
        assertEquals("John Doe", result.username());
        assertEquals("Test content", result.content());

        verify(reclamationService, times(1)).addWithEmail(inputDto);
    }
}

// We recommend installing an extension to run java tests.
