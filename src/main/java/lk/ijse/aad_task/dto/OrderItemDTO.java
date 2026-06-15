package lk.ijse.aad_task.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@AllArgsConstructor
@NoArgsConstructor
@Data

public class OrderItemDTO {
    private Long orderItemId;
    private Long orderId;
    private Long itemId;
    private int quantity;

}
