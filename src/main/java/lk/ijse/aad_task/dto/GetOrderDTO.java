package lk.ijse.aad_task.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@AllArgsConstructor
@NoArgsConstructor
@Data

public class GetOrderDTO {
    private Long orderId;
    private String customerName;
    private List<ItemDTO> items;
}
