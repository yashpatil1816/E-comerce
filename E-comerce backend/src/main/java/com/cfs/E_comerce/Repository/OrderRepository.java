package com.cfs.E_comerce.Repository;


import com.cfs.E_comerce.model.Orders;
import com.cfs.E_comerce.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface OrderRepository extends JpaRepository<Orders, Long> {

    List<Orders> findByUser(User user);

    List<Orders> findByStatus(String status);
}