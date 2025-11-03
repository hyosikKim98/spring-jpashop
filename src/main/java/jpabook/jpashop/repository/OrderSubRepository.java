package jpabook.jpashop.repository;

import jpabook.jpashop.domain.Order;
import jpabook.jpashop.domain.OrderStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface OrderSubRepository extends JpaRepository<Order, Long> {
//    Order findByOrderId(Long id);
    List<Order> findAllByMember_NameAndStatus(String name, OrderStatus status);
    List<Order> findAllByMember_Name(String name);
    List<Order> findAllByStatus(OrderStatus status);
}
