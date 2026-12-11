package uk.gov.ch.service.emergencyauthcode.impl;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import uk.gov.ch.model.emergencyauthcode.jsondatamodels.CorporateBodyAppointment;
import uk.gov.ch.model.emergencyauthcode.jsondatamodels.CorporateBodyAppointments;
import uk.gov.ch.model.emergencyauthcode.jsondatamodels.CorporateBodyEFilingStatus;
import uk.gov.ch.model.emergencyauthcode.sqldatamodels.CorporateBodyAppointmentDataModel;
import uk.gov.ch.repository.officers.EmergencyAuthCodeEligibleOfficersRepository;
import uk.gov.ch.service.emergencyauthcode.EmergencyOfficersService;
import uk.gov.ch.transformers.emergencyauthcode.EmergencyOfficersTransformer;
import uk.gov.ch.util.Constants;
import uk.gov.companieshouse.logging.Logger;
import uk.gov.companieshouse.logging.LoggerFactory;

import java.util.List;

@Service
public class EmergencyOfficersServiceImpl implements EmergencyOfficersService {

    private static final Logger LOGGER = LoggerFactory.getLogger(
            Constants.APPLICATION_NAME_SPACE);

    private final EmergencyAuthCodeEligibleOfficersRepository emergencyAuthCodeEligibleOfficersRepository;

    private final EmergencyOfficersTransformer emergencyOfficersTransformer;

    public EmergencyOfficersServiceImpl(EmergencyAuthCodeEligibleOfficersRepository emergencyAuthCodeEligibleOfficersRepository, EmergencyOfficersTransformer emergencyOfficersTransformer) {
        this.emergencyAuthCodeEligibleOfficersRepository = emergencyAuthCodeEligibleOfficersRepository;
        this.emergencyOfficersTransformer = emergencyOfficersTransformer;
    }

    @Override
    public CorporateBodyAppointments getEligibleOfficersEmergencyAuthCode(
            String incorporationNumber, Pageable pageable) {

        LOGGER.info("Calling repository to retrieve eligible officers for " + incorporationNumber);

        Page<CorporateBodyAppointmentDataModel> officersPage = emergencyAuthCodeEligibleOfficersRepository.findEligibleOfficersEmergencyAuthCode(
                incorporationNumber, pageable);

        List<CorporateBodyAppointment> corporateBodyAppointmentList =
                emergencyOfficersTransformer.convert(officersPage);

        CorporateBodyAppointments corporateBodyAppointments = new CorporateBodyAppointments();

        corporateBodyAppointments.setItemsPerPage(officersPage.getSize());
        corporateBodyAppointments.setTotalResults((int) officersPage.getTotalElements());
        corporateBodyAppointments.setStartIndex(officersPage.getNumber());
        corporateBodyAppointments.setItems(corporateBodyAppointmentList);

        return corporateBodyAppointments;
    }

    @Override
    public CorporateBodyAppointment getEligibleOfficer(String incorporationNumber,
            String officerId) {

        LOGGER.info("Calling repository to retrieve officer " + officerId + " for company number "
                + incorporationNumber);

        CorporateBodyAppointmentDataModel eligibleOfficersDataModel = emergencyAuthCodeEligibleOfficersRepository.findEligibleOfficer(
                incorporationNumber, officerId);

        if (eligibleOfficersDataModel == null) {
            return null;
        }

        return emergencyOfficersTransformer.convert(eligibleOfficersDataModel);
    }

    @Override
    public CorporateBodyEFilingStatus checkIfEFiledLastThirtyDays(String incorporationNumber) {

        LOGGER.info("Checking if the company has filed in the last thirty days: "
                + incorporationNumber);

        Boolean eFilingStatus =
                emergencyAuthCodeEligibleOfficersRepository.findEFilingsInLastThirtyDays(
                        incorporationNumber) > 0L;

        CorporateBodyEFilingStatus corporateBodyEFilingStatus = new CorporateBodyEFilingStatus();
        corporateBodyEFilingStatus.setEfilingFoundInPeriod(eFilingStatus);

        return corporateBodyEFilingStatus;
    }
}
