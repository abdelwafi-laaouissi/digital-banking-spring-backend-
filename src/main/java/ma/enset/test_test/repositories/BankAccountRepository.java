package ma.enset.test_test.repositories;

import ma.enset.test_test.entities.BankAccount;
import ma.enset.test_test.entities.Customer;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface BankAccountRepository extends JpaRepository<BankAccount, String> {
    Page<BankAccount> findAll(Pageable pageable);

    List<BankAccount> findByCustomer(Customer customer);
}
