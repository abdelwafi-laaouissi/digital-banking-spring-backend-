package ma.enset.test_test.dtos;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import ma.enset.test_test.entities.BankAccount;

import java.util.List;

@Data
public class CustomerDTO {

    private Long id;
    private String name;
    private String email;

}
