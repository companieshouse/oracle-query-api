package uk.gov.ch.service.dissolution.impl;

import org.springframework.stereotype.Service;
import uk.gov.ch.model.dissolution.DissolutionActiveJson;
import uk.gov.ch.repository.dissolution.DissolutionRepository;
import uk.gov.ch.service.dissolution.DissolutionService;

@Service
public class DissolutionServiceImpl implements DissolutionService {

    private final DissolutionRepository dissolutionRepository;

    public DissolutionServiceImpl(DissolutionRepository dissolutionRepository) {
        this.dissolutionRepository = dissolutionRepository;
    }

    @Override
    public DissolutionActiveJson isDissolutionActive(String companyNumber) {
        DissolutionActiveJson dissolutionActiveJson = new DissolutionActiveJson();
        dissolutionActiveJson.setDissolutionActive(
                dissolutionRepository.isDissolutionActive(companyNumber));

        return dissolutionActiveJson;
    }
}
