package com.topcit.aims.aims.repository;

import com.topcit.aims.aims.dto.response.CustomerSpendingDTO;
import com.topcit.aims.aims.entity.Order;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface OrderRepository extends JpaRepository<Order, Long> {
    @Query("SELECT new com.topcit.aims.aims.dto.response.CustomerSpendingDTO(" +
            "c.fullName, SUM(o.totalAmount)) " +
            "FROM Order o " +
            "JOIN o.customer c " +
            "GROUP BY c.fullName")
    List<CustomerSpendingDTO> getCustomerSpendings();
}
