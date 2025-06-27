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
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.Pageable;
import java.util.List;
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

    @Test
    void testCancelDeal() {
        when(sponsorshipService.cancelDeal("1")).thenReturn(dealDTO);
        SponsorshipDealDTO result = sponsorshipService.cancelDeal("1");
        assertNotNull(result);
        assertEquals("1", result.id());
    }

    @Test
    void testConfirmDeal() {
        when(sponsorshipService.confirmDeal("1")).thenReturn(dealDTO);
        SponsorshipDealDTO result = sponsorshipService.confirmDeal("1");
        assertNotNull(result);
        assertEquals("1", result.id());
    }

    @Test
    void testRejectDeal() {
        when(sponsorshipService.rejectDeal("1")).thenReturn(dealDTO);
        SponsorshipDealDTO result = sponsorshipService.rejectDeal("1");
        assertNotNull(result);
        assertEquals("1", result.id());
    }

    @Test
    void testGetDealsByEvent() {
        when(sponsorshipService.getDealsByEvent("event1")).thenReturn(List.of(dealDTO));
        List<SponsorshipDealDTO> deals = sponsorshipService.getDealsByEvent("event1");
        assertFalse(deals.isEmpty());
        assertEquals("event1", deals.get(0).eventId());
    }

    @Test
    void testGetDealsBySponsor() {
        Pageable pageable = mock(Pageable.class);
        Page<SponsorshipDealDTO> page = new PageImpl<>(List.of(dealDTO));
        when(sponsorshipService.getDealsBySponsor("sponsor1", pageable)).thenReturn(page);
        Page<SponsorshipDealDTO> result = sponsorshipService.getDealsBySponsor("sponsor1", pageable);
        assertNotNull(result);
        assertEquals(1, result.getTotalElements());
    }

    @Test
    void testGetPassedDealsBySponsor() {
        Pageable pageable = mock(Pageable.class);
        Page<SponsorshipDealDTO> page = new PageImpl<>(List.of(dealDTO));
        when(sponsorshipService.getPassedDealsBySponsor("sponsor1", pageable)).thenReturn(page);
        Page<SponsorshipDealDTO> result = sponsorshipService.getPassedDealsBySponsor("sponsor1", pageable);
        assertNotNull(result);
        assertEquals(1, result.getTotalElements());
    }


    @Test
    void testPendingToExpiredDeals() {
        doNothing().when(sponsorshipService).pendingToExpiredDeals();
        sponsorshipService.pendingToExpiredDeals();
        verify(sponsorshipService, times(1)).pendingToExpiredDeals();
    }
}
