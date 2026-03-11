package soat_fiap.siaes.infrastructure.gateways.orderItem;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.Pageable;
import soat_fiap.siaes.infrastructure.persistence.orderItem.entity.OrderItemEntity;
import soat_fiap.siaes.infrastructure.persistence.orderItem.repository.OrderItemJpaRepository;
import soat_fiap.siaes.interfaces.orderItem.dto.OrderItemResponse;
import soat_fiap.siaes.shared.utils.PageResponse;

import java.util.Collections;
import java.util.List;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class OrderItemRepositoryGatewayTest {

    @Mock
    private OrderItemJpaRepository repository;

    @InjectMocks
    private OrderItemRepositoryGateway gateway;

    @Test
    void shouldFindAllByOrderActivityId() {
        UUID activityId = UUID.randomUUID();
        when(repository.findAllByOrderActivityId(activityId)).thenReturn(Collections.emptyList());

        List<OrderItemResponse> result = gateway.findAllByOrderActivityId(activityId);

        assertNotNull(result);
        verify(repository).findAllByOrderActivityId(activityId);
    }

    @Test
    void shouldFindAll() {
        Page<OrderItemEntity> page = new PageImpl<>(Collections.emptyList());
        when(repository.findAll(any(Pageable.class))).thenReturn(page);

        PageResponse<OrderItemResponse> result = gateway.findAll(0, 10);

        assertNotNull(result);
        verify(repository).findAll(any(Pageable.class));
    }
}
