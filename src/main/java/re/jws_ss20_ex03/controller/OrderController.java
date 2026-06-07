package re.jws_ss20_ex03.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import re.jws_ss20_ex03.dto.OrderSummaryDTO;
import re.jws_ss20_ex03.service.OrderService;

@RestController
@RequestMapping("/api/inventory/orders")
@RequiredArgsConstructor
public class OrderController {

    private final OrderService orderService;

    @GetMapping("/my-summary")
    public ResponseEntity<OrderSummaryDTO> getMySummary() {
        return ResponseEntity.ok(orderService.getMySummary());
    }
}
