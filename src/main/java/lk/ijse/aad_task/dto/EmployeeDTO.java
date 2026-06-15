package lk.ijse.aad_task.dto;

import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import lk.ijse.aad_task.enumuration.EmployeeRoles;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class EmployeeDTO {
    private Long empId;
    private String empName;
    @Enumerated(EnumType.STRING)
    private EmployeeRoles empRole;
    private String empAddress;
    private String empPhone;
}
