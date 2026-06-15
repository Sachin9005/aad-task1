package lk.ijse.aad_task.service.impl;

import lk.ijse.aad_task.dto.CustomerDTO;
import lk.ijse.aad_task.dto.GetOrderDTO;
import lk.ijse.aad_task.dto.ItemDTO;
import lk.ijse.aad_task.entity.Customer;
import lk.ijse.aad_task.entity.Items;
import lk.ijse.aad_task.entity.Order;
import lk.ijse.aad_task.entity.OrderItem;
import lk.ijse.aad_task.repository.CustomerRepository;
import lk.ijse.aad_task.service.CustomerService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
@Slf4j
public class CustomerServiceImpl implements CustomerService {
    private final CustomerRepository customerRepository;
    public CustomerServiceImpl(CustomerRepository customerRepository) {
        this.customerRepository = customerRepository;
    }
    @Override
    public void saveCustomer(CustomerDTO customerDTO) {
        try {
            Customer customer = new Customer();
            customer.setCusName(customerDTO.getCusName());
            customer.setCusAddress(customerDTO.getCusAddress());
            customer.setCusContact(customerDTO.getCusContact());
            customerRepository.save(customer);
        } catch (Exception e) {
            log.error("Error saving customer: {}", e.getMessage());
            throw new RuntimeException(e);
        }
    }

    @Override
    public void updateCustomer(CustomerDTO customerDTO) {
        try {
            Optional<Customer> customerOptional = customerRepository.findById(customerDTO.getCusId());
            if (!customerOptional.isPresent()) {
                throw new RuntimeException("Customer not found with id: " + customerDTO.getCusId());
            }
            Customer customer =  customerOptional.get();
            customer.setCusName(customerDTO.getCusName());
            customer.setCusAddress(customerDTO.getCusAddress());
            customer.setCusContact(customerDTO.getCusContact());
            customerRepository.save(customer);
        } catch (Exception e) {
            log.error("Error updating customer: {}", e.getMessage());
            throw new RuntimeException(e);
        }
    }

    @Override
    public List<CustomerDTO> getAllCustomers() {
        try {
            List<Customer> customers = customerRepository.findAll();
            List<CustomerDTO> customerDTOS = new ArrayList<>();
            for (Customer customer : customers) {
                CustomerDTO customerDTO = new CustomerDTO();
                customerDTO.setCusName(customer.getCusName());
                customerDTO.setCusAddress(customer.getCusAddress());
                customerDTO.setCusContact(customer.getCusContact());
                customerDTOS.add(customerDTO);
            }
            return customerDTOS;
        } catch (Exception e) {
            log.error("Error getting all customer: {}", e.getMessage());
            throw new RuntimeException(e);
        }
    }

    @Override
    public CustomerDTO getCustomerById(Long id) {
        try {
            Optional<Customer> customerOptional = customerRepository.findById(id);
            if (!customerOptional.isPresent()) {
                throw new RuntimeException("Customer not found with id: " + id);
            }
            CustomerDTO customerDTO = new CustomerDTO();
            customerDTO.setCusId(customerOptional.get().getCusId());
            customerDTO.setCusName(customerOptional.get().getCusName());
            customerDTO.setCusAddress(customerOptional.get().getCusAddress());
            customerDTO.setCusContact(customerOptional.get().getCusContact());
            return customerDTO;
        } catch (Exception e) {
            log.error("Error getting customer: {}", e.getMessage());
            throw new RuntimeException(e);
        }
    }

    @Override
    public List<GetOrderDTO> getAllOrders(Long customerId) {
        try {
            Optional<Customer> customerOptional = customerRepository.findById(customerId);
            if (!customerOptional.isPresent()) {
                throw new RuntimeException("Customer not found with id: " + customerId);
            }
            List<Order> orders = customerOptional.get().getOrders();
            List<GetOrderDTO> getOrderDTOS = new ArrayList<>();
            for (Order order : orders) {
                GetOrderDTO getOrderDTO = new GetOrderDTO();
                getOrderDTO.setOrderId(order.getOrderId());
                getOrderDTO.setCustomerName(order.getCustomer().getCusName());
                List<OrderItem> orderItems = order.getOrderItem();
                List<ItemDTO> itemDTOs = new ArrayList<>();

                for (OrderItem orderItem : orderItems) {
                    Items items = orderItem.getItems();
                    ItemDTO itemDTO = new ItemDTO();
                    itemDTO.setItemId(items.getItemId());
                    itemDTO.setItemName(items.getItemName());
                    itemDTO.setItemDescription(items.getItemDescription());
                    itemDTO.setItemPrice(items.getItemPrice());
                    itemDTO.setItemQty(items.getItemQty());
                    itemDTOs.add(itemDTO);
                }
                getOrderDTO.setItems(itemDTOs);
                getOrderDTOS.add(getOrderDTO);
            }
            return getOrderDTOS;
        } catch (Exception e) {
            log.error("Error getting all orders: {}", e.getMessage());
            throw e;
        }
    }
}
