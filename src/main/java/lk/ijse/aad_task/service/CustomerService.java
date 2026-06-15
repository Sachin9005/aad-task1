package lk.ijse.aad_task.service;

import lk.ijse.aad_task.dto.CustomerDTO;
import lk.ijse.aad_task.dto.GetOrderDTO;

import java.util.List;

public interface CustomerService {
    void saveCustomer(CustomerDTO customerDTO);
    void updateCustomer(CustomerDTO customerDTO);
    List<CustomerDTO> getAllCustomers();
    CustomerDTO  getCustomerById(Long id);
    List<GetOrderDTO>  getAllOrders(Long customerId);

}
