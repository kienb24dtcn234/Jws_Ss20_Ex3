package re.jws_ss20_ex03.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import re.jws_ss20_ex03.entity.PurchaseOrder;
import java.util.List;

public interface PurchaseOrderRepository extends JpaRepository<PurchaseOrder, Long> {
    List<PurchaseOrder> findAllByUserId(Long userId);
}
