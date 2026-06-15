package lk.ijse.aad_task.controller;

import lk.ijse.aad_task.constant.CommonResponse;
import lk.ijse.aad_task.dto.GetOrderDTO;
import lk.ijse.aad_task.dto.SaveOrderDTO;
import lk.ijse.aad_task.service.OrderService;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.*;

import java.util.List;

import static lk.ijse.aad_task.constant.ResponseMassage.SUCCESS_MASSAGE;

@RestController
@RequestMapping(value = "v1/orders")
public class OrderController {

    private final OrderService orderService;

    public OrderController(OrderService orderService) {
        this.orderService = orderService;
    }

    @PostMapping(produces = MediaType.APPLICATION_JSON_VALUE)
    public CommonResponse placeOrder(@RequestBody SaveOrderDTO saveOrderDTO) {
        orderService.placeOrder(saveOrderDTO);
        return new CommonResponse(0, SUCCESS_MASSAGE);
    }

    @GetMapping(produces = MediaType.APPLICATION_JSON_VALUE)
    public CommonResponse getAllOrders(@RequestParam (value = "customerName", required = false) String customerName){
        List<GetOrderDTO> filterOrder = orderService.filterOrder(customerName);
        return new CommonResponse(0,filterOrder, SUCCESS_MASSAGE);
    }
}
