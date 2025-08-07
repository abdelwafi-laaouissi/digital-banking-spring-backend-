package ma.enset.test_test.services;

import ma.enset.test_test.dtos.*;
import ma.enset.test_test.entities.BankAccount;
import ma.enset.test_test.entities.CurrentAccount;
import ma.enset.test_test.entities.Customer;
import ma.enset.test_test.entities.SavingAccount;
import ma.enset.test_test.exceptions.BalanceNotSufficientException;
import ma.enset.test_test.exceptions.BankAccountFoundException;
import ma.enset.test_test.exceptions.CustomerNotFoundException;
import org.springframework.beans.factory.annotation.Autowired;

import java.util.List;

public interface BankAccountService {

    CustomerDTO saveCustomer(CustomerDTO customerDTO);
    CurrentBankAccountDTO saveCurrentBankAccount(double initialBalance, double overDraft, Long customerId) throws CustomerNotFoundException;
    SavingBankAccountDTO saveSavingBankAccount(double initialBalance, double interstRate, Long customerId) throws CustomerNotFoundException;

    List<CustomerDTO> listCustomers();
    BankAccountDTO getBankAccount(String accountId) throws BankAccountFoundException;
    void debit(String accountId, double amount, String description) throws BalanceNotSufficientException, BankAccountFoundException;
    void credit(String accountId, double amount, String description) throws BankAccountFoundException;
    void transfer(String accountIdSource, String accountIdDestination, double amount) throws BankAccountFoundException, BalanceNotSufficientException;

    List<BankAccountDTO> bankAccountList();

    CustomerDTO getCustomer(Long customerId) throws CustomerNotFoundException;

    CustomerDTO updateCustomer(CustomerDTO customerDTO);

    void deleteCustomer(Long customerId);

    List<AccountOperationDTO> accountHistory(String accountId);

    AccountHistoryDTO getAccountHistory(String accountId, int page, int size) throws BankAccountFoundException;

    List<CustomerDTO> searchCustomers(String keyword);

    List<BankAccountDTO> bankAccountListOfCustomer(Long customerId);
}
