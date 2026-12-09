package com.mycompany.myapp.service.impl;

import com.mycompany.myapp.domain.BankAccount;
import com.mycompany.myapp.repository.BankAccountRepository;
import com.mycompany.myapp.service.BankAccountService;
import java.util.List;
import java.util.Optional;
import java.util.function.Consumer;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * Service Implementation for managing {@link com.mycompany.myapp.domain.BankAccount}.
 */
@Service
@Transactional
public class BankAccountServiceImpl implements BankAccountService {

    private static final Logger LOG = LoggerFactory.getLogger(BankAccountServiceImpl.class);

    private final BankAccountRepository bankAccountRepository;

    public BankAccountServiceImpl(BankAccountRepository bankAccountRepository) {
        this.bankAccountRepository = bankAccountRepository;
    }

    @Override
    public BankAccount save(BankAccount bankAccount) {
        LOG.debug("Request to save BankAccount : {}", bankAccount);
        return bankAccountRepository.save(bankAccount);
    }

    @Override
    public BankAccount update(BankAccount bankAccount) {
        LOG.debug("Request to update BankAccount : {}", bankAccount);
        return bankAccountRepository.save(bankAccount);
    }

    @Override
    public Optional<BankAccount> partialUpdate(BankAccount bankAccount) {
        LOG.debug("Request to partially update BankAccount : {}", bankAccount);

        return bankAccountRepository
            .findById(bankAccount.getId())
            .map(existingBankAccount -> {
                updateIfPresent(existingBankAccount::setName, bankAccount.getName());
                updateIfPresent(existingBankAccount::setGuid, bankAccount.getGuid());
                updateIfPresent(existingBankAccount::setBankNumber, bankAccount.getBankNumber());
                updateIfPresent(existingBankAccount::setAgencyNumber, bankAccount.getAgencyNumber());
                updateIfPresent(existingBankAccount::setLastOperationDuration, bankAccount.getLastOperationDuration());
                updateIfPresent(existingBankAccount::setMeanOperationDuration, bankAccount.getMeanOperationDuration());
                updateIfPresent(existingBankAccount::setMeanQueueDuration, bankAccount.getMeanQueueDuration());
                updateIfPresent(existingBankAccount::setBalance, bankAccount.getBalance());
                updateIfPresent(existingBankAccount::setOpeningDay, bankAccount.getOpeningDay());
                updateIfPresent(existingBankAccount::setLastOperationDate, bankAccount.getLastOperationDate());
                updateIfPresent(existingBankAccount::setActive, bankAccount.getActive());
                updateIfPresent(existingBankAccount::setAccountType, bankAccount.getAccountType());
                updateIfPresent(existingBankAccount::setAttachment, bankAccount.getAttachment());
                updateIfPresent(existingBankAccount::setAttachmentContentType, bankAccount.getAttachmentContentType());
                updateIfPresent(existingBankAccount::setDescription, bankAccount.getDescription());

                return existingBankAccount;
            })
            .map(bankAccountRepository::save);
    }

    public List<BankAccount> findAllWithEagerRelationships() {
        return bankAccountRepository.findAllWithEagerRelationships();
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<BankAccount> findOne(Long id) {
        LOG.debug("Request to get BankAccount : {}", id);
        return bankAccountRepository.findOneWithEagerRelationships(id);
    }

    @Override
    public void delete(Long id) {
        LOG.debug("Request to delete BankAccount : {}", id);
        bankAccountRepository.deleteById(id);
    }

    private <T> void updateIfPresent(Consumer<T> setter, T value) {
        if (value != null) {
            setter.accept(value);
        }
    }
}
