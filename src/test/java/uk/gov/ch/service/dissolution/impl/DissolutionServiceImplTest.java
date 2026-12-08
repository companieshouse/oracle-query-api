package uk.gov.ch.service.dissolution.impl;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.Mockito.when;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import uk.gov.ch.model.dissolution.DissolutionActiveJson;
import uk.gov.ch.repository.dissolution.DissolutionRepository;

@ExtendWith(MockitoExtension.class)
class DissolutionServiceImplTest {

    private static final String COMPANY_NUMBER = "12345678";

    @InjectMocks
    private DissolutionServiceImpl dissolutionService;

    @Mock
    private DissolutionRepository dissolutionRepository;

    @Test
    @DisplayName("Is dissolution active - true")
    void testIsDissolutionActive() {
        when(dissolutionRepository.isDissolutionActive(COMPANY_NUMBER)).thenReturn(true);

        DissolutionActiveJson result = dissolutionService.isDissolutionActive(COMPANY_NUMBER);

        assertTrue(result.isDissolutionActive());
    }

    @Test
    @DisplayName("Is dissolution active - false")
    void testIsDissolutionNotActive() {
        when(dissolutionRepository.isDissolutionActive(COMPANY_NUMBER)).thenReturn(false);

        DissolutionActiveJson result = dissolutionService.isDissolutionActive(COMPANY_NUMBER);

        assertFalse(result.isDissolutionActive());
    }
}
