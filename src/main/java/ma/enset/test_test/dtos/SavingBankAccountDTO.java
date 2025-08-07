package ma.enset.test_test.dtos;

import lombok.Data;
import ma.enset.test_test.enums.AccountStatus;
import java.util.Date;


@Data
public class SavingBankAccountDTO extends BankAccountDTO {

    private String id;
    private double balance;
    private Date createdAt;
    private AccountStatus status;
    private CustomerDTO customerDTO;
    private double interestRate;


}
