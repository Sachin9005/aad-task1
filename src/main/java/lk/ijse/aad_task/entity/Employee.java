package lk.ijse.aad_task.entity;


import jakarta.persistence.*;
import lk.ijse.aad_task.enumuration.EmployeeRoles;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor

@Entity
@Table(name = "employee")
public class Employee {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long empId;
    private String empName;
    @Enumerated(EnumType.STRING)
    private EmployeeRoles empRole;
    private String empAddress;
    private String empPhone;
}
