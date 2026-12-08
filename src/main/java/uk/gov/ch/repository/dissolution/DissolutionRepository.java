package uk.gov.ch.repository.dissolution;

import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;
import uk.gov.ch.OracleQueryApplication;
import uk.gov.companieshouse.logging.Logger;
import uk.gov.companieshouse.logging.LoggerFactory;

@Repository
public class DissolutionRepository {

    private static final Logger LOGGER = LoggerFactory.getLogger(
            OracleQueryApplication.APPLICATION_NAME_SPACE);

    private static final String COUNT_ACTIVE_VOLUNTARY_DISSOLUTIONS_SQL =
            "SELECT COUNT(*) FROM compliance_case cc "
                    + "INNER JOIN corporate_body cb ON cb.corporate_body_id = cc.corporate_body_id "
                    + "WHERE cb.incorporation_number = ? "
                    + "AND cc.open_comply_case_ind = 'Y' "
                    + "AND cc.filed_voluntary_dissolve_ind = 'Y'";

    private final JdbcTemplate jdbcTemplate;

    public DissolutionRepository(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    public boolean isDissolutionActive(String companyNumber) {
        Long count = jdbcTemplate.queryForObject(COUNT_ACTIVE_VOLUNTARY_DISSOLUTIONS_SQL,
                Long.class, companyNumber);

        boolean active = count != null && count > 0;

        LOGGER.debug("Dissolution active is " + active + " for company number "
                + companyNumber);

        return active;
    }
}
