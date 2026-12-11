package uk.gov.ch.service.officer.bankrupt;

import uk.gov.ch.model.officer.bankrupt.ScottishBankruptOfficerSearch;
import uk.gov.ch.model.officer.bankrupt.ScottishBankruptOfficerSearchResults;


/**
 * Contract defining the methods available to handle bankrupt officer data
 */
public interface BankruptOfficerService {

    /**
     * Searches for Scottish bankrupt officers using the supplied filtering and pagination criteria.
     *
     * @param search the search criteria containing filters and pagination settings
     * @return the matching Scottish bankrupt officer search results, including result items and pagination metadata
     */
    ScottishBankruptOfficerSearchResults getScottishBankruptOfficers(ScottishBankruptOfficerSearch search);

}
