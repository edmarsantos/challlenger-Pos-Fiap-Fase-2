package soat_fiap.siaes.application.useCase.inventory.part;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import soat_fiap.siaes.application.gateways.inventory.part.PartGateway;
import soat_fiap.siaes.domain.inventory.model.Part;
import soat_fiap.siaes.shared.utils.PageResponse;
import soat_fiap.siaes.shared.utils.PaginationRequest;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class ListPartsUseCaseTest {

    @Mock
    private PartGateway partGateway;

    @InjectMocks
    private ListPartsUseCase listPartsUseCase;

    @Test
    void execute_shouldReturnPagedParts() {

        PaginationRequest request = new PaginationRequest(0, 10, "id", "ASC");

           List<Part> partsList = List.of(new Part(), new Part());
        PageResponse<Part> expectedResponse = new PageResponse<>(partsList,0, 10,  2L,   1 );

        when(partGateway.findAll(request)).thenReturn(expectedResponse);

       PageResponse<Part> result = listPartsUseCase.execute(request);

        assertThat(result).isNotNull();
        assertThat(result.content()).hasSize(2);
        assertThat(result.totalElements()).isEqualTo(2L);

        verify(partGateway, times(1)).findAll(request);
    }
}
