package uk.gov.ch.repository.dissolution;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.ArgumentMatchers.contains;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.when;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.jdbc.core.JdbcTemplate;

@ExtendWith(MockitoExtension.class)
class DissolutionRepositoryTest {

    private static final String COMPANY_NUMBER = "12345678";

    @Mock
    private JdbcTemplate jdbcTemplate;

    @InjectMocks
    private DissolutionRepository repository;

    @Test
    @DisplayName("Dissolution active - matching open compliance case found")
    void testIsDissolutionActiveWhenCaseFound() {
        when(jdbcTemplate.queryForObject(contains("filed_voluntary_dissolve_ind = 'Y'"),
                eq(Long.class), eq(COMPANY_NUMBER))).thenReturn(1L);

        assertTrue(repository.isDissolutionActive(COMPANY_NUMBER));
    }

    @Test
    @DisplayName("Dissolution active - no matching compliance case")
    void testIsDissolutionActiveWhenNoCaseFound() {
        when(jdbcTemplate.queryForObject(contains("open_comply_case_ind = 'Y'"),
                eq(Long.class), eq(COMPANY_NUMBER))).thenReturn(0L);

        assertFalse(repository.isDissolutionActive(COMPANY_NUMBER));
    }

    @Test
    @DisplayName("Dissolution active - null count is treated as not active")
    void testIsDissolutionActiveWhenCountIsNull() {
        when(jdbcTemplate.queryForObject(contains("compliance_case"), eq(Long.class),
                eq(COMPANY_NUMBER))).thenReturn(null);

        assertFalse(repository.isDissolutionActive(COMPANY_NUMBER));
    }
}
