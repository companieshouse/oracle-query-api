package uk.gov.ch.service.update.impl;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestInstance;
import org.junit.jupiter.api.extension.ExtendWith;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.NullAndEmptySource;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import uk.gov.ch.exception.CorporateBodyDetailsEmailAddressNotFoundException;
import uk.gov.ch.model.corporatebody.sqldatamodels.CorporateBodyDetails;
import uk.gov.ch.model.update.OverseasEntityDataJson;
import uk.gov.ch.repository.corporatebody.CorporateBodyDetailsRepository;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
@TestInstance(TestInstance.Lifecycle.PER_CLASS)
class OverseasEntityDataServiceImplTest {

    private OverseasOverseasEntityDataServiceImpl entityDataService;

    @Mock
    private CorporateBodyDetailsRepository corporateBodyDetailsRepository;

    private static final String COMPANY_NUMBER = "OE12345678";

    @BeforeEach
    void setUp() {
        entityDataService = new OverseasOverseasEntityDataServiceImpl(corporateBodyDetailsRepository);
    }

    @Test
    @DisplayName("Get entity email address - email was found")
    void testGetEmailAddressFound() throws CorporateBodyDetailsEmailAddressNotFoundException {
        CorporateBodyDetails corporateBodyDetails = new CorporateBodyDetails();
        corporateBodyDetails.setEmailAddress("franksinatra@ratpack.com");

        when(corporateBodyDetailsRepository.getEmailAddress(COMPANY_NUMBER)).thenReturn(corporateBodyDetails);

        OverseasEntityDataJson result = entityDataService.getEntityEmail(COMPANY_NUMBER);

        assertEquals(result.getEmailAddress(), corporateBodyDetails.getEmailAddress());
        verify(corporateBodyDetailsRepository, times(1)).getEmailAddress(COMPANY_NUMBER);
    }

    @ParameterizedTest
    @NullAndEmptySource
    @DisplayName("Get entity email address - email not found when null or empty")
    void testGetEmailAddressNotFound(String emailAddress) throws CorporateBodyDetailsEmailAddressNotFoundException {
        CorporateBodyDetails dataWithNoEmail = new CorporateBodyDetails();
        dataWithNoEmail.setEmailAddress(emailAddress);

        when(corporateBodyDetailsRepository.getEmailAddress(COMPANY_NUMBER)).thenReturn(dataWithNoEmail);

        assertThrows(CorporateBodyDetailsEmailAddressNotFoundException.class, () -> entityDataService.getEntityEmail(COMPANY_NUMBER));

        verify(corporateBodyDetailsRepository, times(1)).getEmailAddress(COMPANY_NUMBER);
    }
}
