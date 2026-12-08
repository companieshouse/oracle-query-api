package uk.gov.ch.controller.dissolution;

import jakarta.validation.constraints.Pattern;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;
import uk.gov.ch.OracleQueryApplication;
import uk.gov.ch.model.dissolution.DissolutionActiveJson;
import uk.gov.ch.service.dissolution.DissolutionService;
import uk.gov.companieshouse.logging.Logger;
import uk.gov.companieshouse.logging.LoggerFactory;

@RestController
public class DissolutionController {

    private static final Logger LOGGER = LoggerFactory.getLogger(
            OracleQueryApplication.APPLICATION_NAME_SPACE);

    private final DissolutionService dissolutionService;

    public DissolutionController(DissolutionService dissolutionService) {
        this.dissolutionService = dissolutionService;
    }

    @GetMapping("/company/{companyNumber}/dissolution-active")
    public ResponseEntity<DissolutionActiveJson> isDissolutionActive(
            @PathVariable @Pattern(regexp = "^[A-Z0-9]+$", message = "Invalid company number") String companyNumber) { // NOSONAR really do want 0-9 here not any digit

        LOGGER.info("Checking if dissolution is active for: " + companyNumber);

        return ResponseEntity.ok(dissolutionService.isDissolutionActive(companyNumber));
    }
}
