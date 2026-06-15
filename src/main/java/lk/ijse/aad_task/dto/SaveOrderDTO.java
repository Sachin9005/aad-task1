package lk.ijse.aad_task.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class SaveOrderDTO {
    private Long orderId;
    private String orderDate;
    private double totalAmount;
    private String orderStatus;
    private List<OrderItemDTO> items;
    private Long customerIds;
}
