package uk.gov.ch.service.dissolution;

import uk.gov.ch.model.dissolution.DissolutionActiveJson;

public interface DissolutionService {

    DissolutionActiveJson isDissolutionActive(String companyNumber);
}
