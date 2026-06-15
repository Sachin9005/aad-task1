package lk.ijse.aad_task.controller;

import lk.ijse.aad_task.constant.CommonResponse;
import lk.ijse.aad_task.dto.CustomerDTO;
import lk.ijse.aad_task.dto.GetOrderDTO;
import lk.ijse.aad_task.service.CustomerService;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.*;

import java.util.List;

import static lk.ijse.aad_task.constant.ResponseMassage.SUCCESS_MASSAGE;

@RestController
@RequestMapping(value = "v1/customers")
public class CustomerController {

    private final CustomerService customerService;
    public CustomerController(CustomerService customerService) {
        this.customerService = customerService;
    }

    @PostMapping(produces = MediaType.APPLICATION_JSON_VALUE)
    public CommonResponse createCustomer(@RequestBody CustomerDTO customerDTO) {
        customerService.saveCustomer(customerDTO);
       return new CommonResponse(0,SUCCESS_MASSAGE);
    }

    @PutMapping(produces = MediaType.APPLICATION_JSON_VALUE)
    public CommonResponse updateCustomer(@RequestBody CustomerDTO customerDTO) {
        customerService.updateCustomer(customerDTO);
        return new CommonResponse(0, SUCCESS_MASSAGE);
    }

    @GetMapping(produces = MediaType.APPLICATION_JSON_VALUE)
    public CommonResponse getAllCustomers() {
        List<CustomerDTO> customerDTOS = customerService.getAllCustomers();
        return new CommonResponse(0,customerDTOS,SUCCESS_MASSAGE);
    }

    @GetMapping(value = "/{id}",produces = MediaType.APPLICATION_JSON_VALUE)
    public CommonResponse getCustomerById(@PathVariable Long id) {
        CustomerDTO customerDTO = customerService.getCustomerById(id);
        return new CommonResponse(0,customerDTO,SUCCESS_MASSAGE);
    }

    @GetMapping(value = "/filter/{id}",produces = MediaType.APPLICATION_JSON_VALUE)
    public CommonResponse filterOrder(@PathVariable Long id) {
        List<GetOrderDTO> orders = customerService.getAllOrders(id);
        return new CommonResponse(0, orders, SUCCESS_MASSAGE);
    }
}
