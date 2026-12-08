package uk.gov.ch.controller.dissolution;

import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;
import uk.gov.ch.model.dissolution.DissolutionActiveJson;
import uk.gov.ch.service.dissolution.DissolutionService;

@WebMvcTest(DissolutionController.class)
class DissolutionControllerTest {

    private static final String URI = "/company/{companyNumber}/dissolution-active";
    private static final String COMPANY_NUMBER = "12345678";
    private static final String INVALID_COMPANY_NUMBER = "123#5678!";

    @Autowired
    private MockMvc mockMvc;

    @MockitoBean
    private DissolutionService dissolutionService;

    @Test
    @DisplayName("Is dissolution active - returns true")
    void testIsDissolutionActive() throws Exception {
        when(dissolutionService.isDissolutionActive(COMPANY_NUMBER))
                .thenReturn(dissolutionActive(true));

        mockMvc.perform(get(URI, COMPANY_NUMBER))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.is_dissolution_active").value(true));
    }

    @Test
    @DisplayName("Is dissolution active - returns false")
    void testIsDissolutionNotActive() throws Exception {
        when(dissolutionService.isDissolutionActive(COMPANY_NUMBER))
                .thenReturn(dissolutionActive(false));

        mockMvc.perform(get(URI, COMPANY_NUMBER))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.is_dissolution_active").value(false));
    }

    @Test
    @DisplayName("Is dissolution active - invalid company number")
    void testIsDissolutionActiveInvalidCompanyNumber() throws Exception {
        mockMvc.perform(get(URI, INVALID_COMPANY_NUMBER))
                .andExpect(status().isBadRequest());
    }

    private DissolutionActiveJson dissolutionActive(boolean active) {
        DissolutionActiveJson json = new DissolutionActiveJson();
        json.setDissolutionActive(active);
        return json;
    }
}
