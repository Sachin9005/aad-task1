package lk.ijse.aad_task.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor

public class CustomerDTO {
    private  Long cusId;
    private String cusName;
    private String cusAddress;
    private String cusContact;
}
