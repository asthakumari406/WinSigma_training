
package com.training.customertransaction;

import java.math.*;
import java.time.*;

public record Transaction(
        String transactionId,
        String customerId,
        String type,
        BigDecimal amount,
        LocalDateTime timestamp
) {
}
