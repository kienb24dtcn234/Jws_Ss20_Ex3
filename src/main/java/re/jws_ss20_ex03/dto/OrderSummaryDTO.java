package re.jws_ss20_ex03.dto;

import lombok.*;
import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class OrderSummaryDTO {
    private double totalSpent;
    private List<String> purchasedItems;
}
