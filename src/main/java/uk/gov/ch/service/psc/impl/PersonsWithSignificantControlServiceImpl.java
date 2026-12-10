package uk.gov.ch.service.psc.impl;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import uk.gov.ch.model.psc.PersonWithSignificantControl;
import uk.gov.ch.repository.psc.PersonsWithSignificantControlRepository;
import uk.gov.ch.service.psc.PersonsWithSignificantControlService;

import java.util.List;

@Service
public class PersonsWithSignificantControlServiceImpl implements
        PersonsWithSignificantControlService {

    private final PersonsWithSignificantControlRepository personsWithSignificantControlRepository;

    public PersonsWithSignificantControlServiceImpl(PersonsWithSignificantControlRepository personsWithSignificantControlRepository) {
        this.personsWithSignificantControlRepository = personsWithSignificantControlRepository;
    }

    @Override
    public List<PersonWithSignificantControl> getPersonsWithSignificantControl(String companyNumber,
            Pageable pageable) {
        Page<PersonWithSignificantControl> pscPage = personsWithSignificantControlRepository
                .findPersonsWithSignificantControl(companyNumber, pageable);
        return pscPage.getContent();
    }
}
