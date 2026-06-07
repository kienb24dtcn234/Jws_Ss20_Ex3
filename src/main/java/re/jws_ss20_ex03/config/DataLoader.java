package re.jws_ss20_ex03.config;

import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;
import re.jws_ss20_ex03.entity.*;
import re.jws_ss20_ex03.repository.*;

import java.time.LocalDate;
import java.util.List;

@Component
@RequiredArgsConstructor
public class DataLoader implements CommandLineRunner {

    private final AppUserRepository appUserRepository;
    private final ProductRepository productRepository;
    private final PurchaseOrderRepository purchaseOrderRepository;
    private final OrderItemRepository orderItemRepository;
    private final PasswordEncoder passwordEncoder;

    @Override
    public void run(String... args) {
        if (appUserRepository.count() > 0) return;

        AppUser user1 = appUserRepository.save(AppUser.builder()
                .username("john")
                .password(passwordEncoder.encode("123456"))
                .email("john@example.com")
                .build());

        AppUser user2 = appUserRepository.save(AppUser.builder()
                .username("jane")
                .password(passwordEncoder.encode("123456"))
                .email("jane@example.com")
                .build());

        Product laptop = productRepository.save(Product.builder().name("Laptop").price(1200.0).build());
        Product phone = productRepository.save(Product.builder().name("Phone").price(800.0).build());
        Product keyboard = productRepository.save(Product.builder().name("Keyboard").price(50.0).build());
        Product mouse = productRepository.save(Product.builder().name("Mouse").price(30.0).build());

        PurchaseOrder order1 = purchaseOrderRepository.save(PurchaseOrder.builder()
                .orderDate(LocalDate.of(2026, 5, 1))
                .status(OrderStatus.COMPLETED)
                .user(user1)
                .build());

        orderItemRepository.save(OrderItem.builder()
                .order(order1).product(laptop).quantity(1).unitPrice(1200.0).build());
        orderItemRepository.save(OrderItem.builder()
                .order(order1).product(mouse).quantity(2).unitPrice(30.0).build());

        PurchaseOrder order2 = purchaseOrderRepository.save(PurchaseOrder.builder()
                .orderDate(LocalDate.of(2026, 5, 15))
                .status(OrderStatus.COMPLETED)
                .user(user1)
                .build());

        orderItemRepository.save(OrderItem.builder()
                .order(order2).product(phone).quantity(1).unitPrice(800.0).build());

        PurchaseOrder order3 = purchaseOrderRepository.save(PurchaseOrder.builder()
                .orderDate(LocalDate.of(2026, 6, 1))
                .status(OrderStatus.CANCELED)
                .user(user1)
                .build());

        orderItemRepository.save(OrderItem.builder()
                .order(order3).product(keyboard).quantity(3).unitPrice(50.0).build());

        PurchaseOrder order4 = purchaseOrderRepository.save(PurchaseOrder.builder()
                .orderDate(LocalDate.of(2026, 5, 20))
                .status(OrderStatus.COMPLETED)
                .user(user2)
                .build());

        orderItemRepository.save(OrderItem.builder()
                .order(order4).product(keyboard).quantity(1).unitPrice(50.0).build());
        orderItemRepository.save(OrderItem.builder()
                .order(order4).product(phone).quantity(1).unitPrice(800.0).build());
    }
}
