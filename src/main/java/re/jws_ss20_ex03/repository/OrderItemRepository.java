package re.jws_ss20_ex03.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import re.jws_ss20_ex03.entity.OrderItem;

public interface OrderItemRepository extends JpaRepository<OrderItem, Long> {
}
