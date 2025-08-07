package ma.enset.test_test.dtos;

import lombok.Data;
import ma.enset.test_test.enums.OperationType;
import java.util.Date;
@Data
public class AccountOperationDTO {

    private Long id;
    private Date operationDate;
    private String description;
    private double amount;
    private OperationType type;


}
