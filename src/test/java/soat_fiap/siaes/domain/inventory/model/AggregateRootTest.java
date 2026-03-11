package soat_fiap.siaes.domain.inventory.model;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class AggregateRootTest {

    @Test
    void shouldStartWithZeroDomainEvents() {
        AggregateRoot root = new AggregateRoot() {};
        assertNotNull(root.getDomainEvents());
        assertTrue(root.getDomainEvents().isEmpty());
    }

    @Test
    void clearDomainEventsShouldNotFailWhenEmpty() {
        AggregateRoot root = new AggregateRoot() {};
        assertDoesNotThrow(root::clearDomainEvents);
        assertTrue(root.getDomainEvents().isEmpty());
    }

}
