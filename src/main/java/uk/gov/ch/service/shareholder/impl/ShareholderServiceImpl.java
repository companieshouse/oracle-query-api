package uk.gov.ch.service.shareholder.impl;

import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import uk.gov.ch.model.shareholder.Shareholder;
import uk.gov.ch.repository.shareholder.ShareholderRepository;
import uk.gov.ch.service.shareholder.ShareholderService;

import java.util.List;

@Service
public class ShareholderServiceImpl implements ShareholderService {

    private final ShareholderRepository shareholderRepository;

    public ShareholderServiceImpl(ShareholderRepository shareholderRepository) {
        this.shareholderRepository = shareholderRepository;
    }

    @Override
    public int getShareholderCount(String incorporationNumber) {
        return shareholderRepository.getShareholderCount(incorporationNumber);
    }

    @Override
    public List<Shareholder> getShareholders(String incorporationNumber, Pageable pageable) {
        return shareholderRepository.getShareholders(incorporationNumber, pageable).toList();
    }

}
