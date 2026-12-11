package uk.gov.ch.service.capital.impl;

import org.springframework.stereotype.Service;
import uk.gov.ch.exception.ServiceException;
import uk.gov.ch.exception.StatementOfCapitalNotFoundException;
import uk.gov.ch.model.capital.StatementOfCapital;
import uk.gov.ch.repository.capital.StatementOfCapitalRepository;
import uk.gov.ch.service.capital.StatementOfCapitalService;
import uk.gov.ch.util.Constants;
import uk.gov.companieshouse.logging.Logger;
import uk.gov.companieshouse.logging.LoggerFactory;

import java.util.List;

@Service
public class StatementOfCapitalServiceImpl implements StatementOfCapitalService {

    private static final Logger LOGGER = LoggerFactory.getLogger(
            Constants.APPLICATION_NAME_SPACE);
    private static final String NOT_FOUND_MESSAGE = "Statement of capital result was returned but empty";

    private final StatementOfCapitalRepository statementOfCapitalRepository;

    public StatementOfCapitalServiceImpl(StatementOfCapitalRepository statementOfCapitalRepository) {
        this.statementOfCapitalRepository = statementOfCapitalRepository;
    }

    @Override
    public StatementOfCapital getStatementOfCapital(String incorporationNumber)
            throws StatementOfCapitalNotFoundException, ServiceException {
        List<StatementOfCapital> statementOfCapitalList = statementOfCapitalRepository.getStatementOfCapital(
                incorporationNumber);
        int size = statementOfCapitalList.size();
        if (size == 1) {
            return statementOfCapitalList.get(0);
        } else {
            if (size != 0) {
                throw new ServiceException("Single result not returned");
            } else {
                LOGGER.error(NOT_FOUND_MESSAGE);
                throw new StatementOfCapitalNotFoundException(NOT_FOUND_MESSAGE);
            }
        }
    }
}
