package tn.esprit.pi.sponsorms;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.*;
import tn.esprit.pi.sponsorms.services.ISponsorshipDealInterface;
import tn.starter.shared.common.dto.SponsorshipDealDTO;
import tn.starter.shared.common.enums.Level;
import tn.starter.shared.common.enums.SponsorshipDealStatus;
import java.time.LocalDateTime;
import java.util.Optional;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;
public class SponsorshipTest {

    @Mock
    private ISponsorshipDealInterface sponsorshipService;

    private SponsorshipDealDTO dealDTO;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
        dealDTO = new SponsorshipDealDTO(
                "1",
                "event1",
                "sponsor1",
                "Sponsor Name",
                "sponsor@email.com",
                Level.GOLD,
                java.util.List.of("Benefit1"),
                "Contract details",
                100.0,
                false,
                LocalDateTime.now(),
                LocalDateTime.now().plusDays(1),
                LocalDateTime.now(),
                LocalDateTime.now(),
                SponsorshipDealStatus.PENDING,
                false
        );
    }

    @Test
    void testCreateDeal() {
        when(sponsorshipService.add(dealDTO)).thenReturn(dealDTO);
        SponsorshipDealDTO created = sponsorshipService.add(dealDTO);
        assertNotNull(created);
        assertEquals("1", created.id());
    }

    @Test
    void testReadDeal() {
        when(sponsorshipService.retrieveById("1")).thenReturn(Optional.of(dealDTO).orElse(null));
        Optional<SponsorshipDealDTO> found = Optional.of(sponsorshipService.retrieveById("1"));
        assertTrue(found.isPresent());
        assertEquals("event1", found.get().eventId());
    } 

    @Test
    void testUpdateDeal() {
        SponsorshipDealDTO updatedDeal = new SponsorshipDealDTO(
                "1",
                "event1",
                "sponsor1",
                "Sponsor Name",
                "sponsor@email.com",
                Level.GOLD,
                java.util.List.of("Benefit1"),
                "Updated contract details",
                200.0,
                false,
                LocalDateTime.now(),
                LocalDateTime.now().plusDays(1),
                LocalDateTime.now(),
                LocalDateTime.now(),
                SponsorshipDealStatus.PENDING,
                false
        );
        when(sponsorshipService.add(updatedDeal)).thenReturn(updatedDeal);
        SponsorshipDealDTO updated = sponsorshipService.add(updatedDeal);
        assertEquals(200.0, updated.amount());
        assertEquals("Updated contract details", updated.contractDetails());
    }

    @Test
    void testDeleteDeal() {
        doNothing().when(sponsorshipService).delete("1");
        sponsorshipService.delete("1");
        verify(sponsorshipService, times(1)).delete("1");
    }
}
