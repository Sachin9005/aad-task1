package lk.ijse.aad_task.service.impl;

import jakarta.transaction.Transactional;
import lk.ijse.aad_task.dto.GetOrderDTO;
import lk.ijse.aad_task.dto.ItemDTO;
import lk.ijse.aad_task.dto.OrderItemDTO;
import lk.ijse.aad_task.dto.SaveOrderDTO;
import lk.ijse.aad_task.entity.Customer;
import lk.ijse.aad_task.entity.Items;
import lk.ijse.aad_task.entity.Order;
import lk.ijse.aad_task.entity.OrderItem;
import lk.ijse.aad_task.repository.CustomerRepository;
import lk.ijse.aad_task.repository.ItemRepository;
import lk.ijse.aad_task.repository.OrderItemRepository;
import lk.ijse.aad_task.repository.OrderRepository;
import lk.ijse.aad_task.service.OrderService;
import lombok.extern.slf4j.Slf4j;

import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
@Slf4j

public class OrderServiceImpl implements OrderService {
    private final OrderRepository orderRepository;
    private final CustomerRepository  customerRepository;
    private final ItemRepository itemRepository;
    private final OrderItemRepository orderItemRepository;
    public OrderServiceImpl(OrderRepository orderRepository, CustomerRepository customerRepository, ItemRepository itemRepository, OrderItemRepository orderItemRepository) {
        this.orderRepository = orderRepository;
        this.customerRepository = customerRepository;
        this.itemRepository = itemRepository;
        this.orderItemRepository = orderItemRepository;
    }
    @Override
    @Transactional(rollbackOn = Exception.class)
    public void placeOrder(SaveOrderDTO saveOrderDTO) {
        try {
            Order order = new Order();
            order.setOrderId(saveOrderDTO.getOrderId());
            order.setOrderDate(saveOrderDTO.getOrderDate());
            order.setTotalAmount(saveOrderDTO.getTotalAmount());
            Optional<Customer> customerOpt = customerRepository.findById(saveOrderDTO.getCustomerIds());
            if (customerOpt.isEmpty()) {
                throw new RuntimeException("Customer not found with ID: " + saveOrderDTO.getCustomerIds());
            }
            order.setCustomer(customerOpt.get());
            Order newOrder = orderRepository.save(order);

            for (OrderItemDTO itemDTO : saveOrderDTO.getItems()) {
                Optional<Items> itemOpt = itemRepository.findById(itemDTO.getItemId());
                if (itemOpt.isEmpty()) {
                    throw new RuntimeException("Item not found with ID: " + itemDTO.getItemId());
                }
                if (Integer.parseInt(itemOpt.get().getItemQty()) < itemDTO.getQuantity()) {
                    throw new RuntimeException("Insufficient quantity for item: " + itemOpt.get().getItemName());
                }
                Items item = itemOpt.get();
                item.setItemQty(String.valueOf(Integer.parseInt(item.getItemQty()) - itemDTO.getQuantity()));
                Items updateItem = itemRepository.save(item);
                if (Integer.parseInt(updateItem.getItemQty()) >= Integer.parseInt(item.getItemQty())) {
                    throw new RuntimeException("Failed to update item quantity for item: " + itemOpt.get().getItemName());
                }

                OrderItem orderItem = new OrderItem();
                orderItem.setOrder(newOrder);
                orderItem.setItems(itemOpt.get());
                orderItem.setQuantity(itemDTO.getQuantity());

                orderItemRepository.save(orderItem);
            }
        } catch (Exception e) {
            log.error("Error placing order: {}", e.getMessage());
            throw e;
        }

    }

    @Override
    public List<GetOrderDTO> filterOrder(String customerName) {
        try {
            List<Order> ordersOpt = orderRepository.findAllByCustomerName(customerName);
            List<GetOrderDTO> getOrderDTOs = new ArrayList<>();
            if (!ordersOpt.isEmpty()) {
                for (Order order : ordersOpt) {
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
                    getOrderDTOs.add(getOrderDTO);
                }
            }
            return getOrderDTOs;
        } catch (Exception e) {
            log.error("Error filtering orders: {}", e.getMessage());
            throw e;
        }
    }
}
