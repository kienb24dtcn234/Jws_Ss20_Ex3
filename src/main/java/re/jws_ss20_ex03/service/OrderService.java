package re.jws_ss20_ex03.service;

import lombok.RequiredArgsConstructor;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;
import re.jws_ss20_ex03.dto. OrderSummaryDTO;
import re.jws_ss20_ex03.entity.AppUser;
import re.jws_ss20_ex03.entity.OrderStatus;
import re.jws_ss20_ex03.entity. PurchaseOrder;
import re.jws_ss20_ex03.repository.AppUserRepository;
import re.jws_ss20_ex03.repository.PurchaseOrderRepository;

import java.util.List;
import java.util.stream. Collectors;

@Service
@RequiredArgsConstructor
public class OrderService {

    private final PurchaseOrderRepository purchaseOrderRepository;
    private final AppUserRepository appUserRepository;

    public OrderSummaryDTO getMySummary() {
        String username = SecurityContextHolder.getContext()
                .getAuthentication().getName();

        AppUser user = appUserRepository.findByUsername(username)
                .orElseThrow(() -> new RuntimeException("User not found"));

        List<PurchaseOrder> allOrders = purchaseOrderRepository.findAllByUserId(user.getId());

        List<PurchaseOrder> completedOrders = allOrders.stream()
                .filter(order -> order.getStatus() == OrderStatus.COMPLETED)
                .collect(Collectors.toList());

        double totalSpent = completedOrders.stream()
                .flatMap(order -> order.getItems().stream())
                .mapToDouble(item -> item.getQuantity() * item.getUnitPrice())
                .sum();

        List<String> purchasedItems = completedOrders.stream()
                .flatMap(order -> order.getItems().stream())
                .map(item -> item.getProduct().getName())
                .distinct()
                .collect(Collectors.toList());

        return OrderSummaryDTO.builder()
                .totalSpent(totalSpent)
                .purchasedItems(purchasedItems)
                .build();
    }
}
