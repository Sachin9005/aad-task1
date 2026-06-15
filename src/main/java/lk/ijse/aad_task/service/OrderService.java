package lk.ijse.aad_task.service;

import lk.ijse.aad_task.dto.GetOrderDTO;
import lk.ijse.aad_task.dto.SaveOrderDTO;

import java.util.List;

public interface OrderService {
        void placeOrder(SaveOrderDTO saveOrderDTO);
        List<GetOrderDTO> filterOrder (String customerName);
}
