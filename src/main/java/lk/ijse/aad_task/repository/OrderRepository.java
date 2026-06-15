package lk.ijse.aad_task.repository;

import lk.ijse.aad_task.entity.Order;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface OrderRepository  extends JpaRepository<Order, Long> {
    @Query(value = "SELECT o FROM Order o " +
            "JOIN Customer c " +
            "ON o.customer.cusId = c.cusId " +
            "WHERE c.cusName LIKE %:customerName%")
    List<Order> findAllByCustomerName(@Param("customerName") String customerName);
}
