package ua.kpi.comsys.dop;

import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.*;

class OrderProcessorTest {

    private final OrderProcessor processor = new OrderProcessor();

    @Test
    void processPending() {
        String expected = """
                Order Status: PENDING
                Details: Order is currently pending processing.
                """;
        assertEquals(expected, processor.process(new Pending()));
    }

    @Test
    void processPaid() {
        String expected = """
                Order Status: PAID
                Details: Payment ID: PAY-123, Amount: $99.99
                """;
        assertEquals(expected,
                processor.process(new Paid("PAY-123", new BigDecimal("99.99"))));
    }

    @Test
    void processShipped() {
        String expected = """
                Order Status: SHIPPED
                Details: Tracking Code: TRK-777, Dispatch Date: 2025-01-15
                """;
        assertEquals(expected,
                processor.process(new Shipped("TRK-777", LocalDate.of(2025, 1, 15))));
    }

    @Test
    void processCancelled() {
        String expected = """
                Order Status: CANCELLED
                Details: Reason: Out of stock
                """;
        assertEquals(expected, processor.process(new Cancelled("Out of stock")));
    }

    @Test
    void processNullThrows() {
        var ex = assertThrows(IllegalArgumentException.class,
                () -> processor.process(null));
        assertEquals("Status cannot be null", ex.getMessage());
    }

    @Test
    void paidNullIdThrows() {
        assertThrows(IllegalArgumentException.class, () -> new Paid(null, BigDecimal.TEN));
    }

    @Test
    void paidBlankIdThrows() {
        assertThrows(IllegalArgumentException.class, () -> new Paid("   ", BigDecimal.TEN));
    }

    @Test
    void paidZeroAmountThrows() {
        assertThrows(IllegalArgumentException.class, () -> new Paid("PAY-1", BigDecimal.ZERO));
    }

    @Test
    void paidNegativeAmountThrows() {
        assertThrows(IllegalArgumentException.class, () -> new Paid("PAY-1", new BigDecimal("-5")));
    }

    @Test
    void paidNullAmountThrows() {
        assertThrows(IllegalArgumentException.class, () -> new Paid("PAY-1", null));
    }

    @Test
    void shippedNullTrackingThrows() {
        assertThrows(IllegalArgumentException.class, () -> new Shipped(null, LocalDate.now()));
    }

    @Test
    void shippedBlankTrackingThrows() {
        assertThrows(IllegalArgumentException.class, () -> new Shipped("", LocalDate.now()));
    }

    @Test
    void shippedNullDateThrows() {
        assertThrows(IllegalArgumentException.class, () -> new Shipped("TRK-1", null));
    }

    @Test
    void cancelledNullReasonThrows() {
        assertThrows(IllegalArgumentException.class, () -> new Cancelled(null));
    }

    @Test
    void cancelledBlankReasonThrows() {
        assertThrows(IllegalArgumentException.class, () -> new Cancelled("  "));
    }

    @Test
    void recordsAreEqualByValue() {
        assertEquals(new Paid("A", BigDecimal.ONE), new Paid("A", BigDecimal.ONE));
        assertEquals(new Pending(), new Pending());
    }
}
