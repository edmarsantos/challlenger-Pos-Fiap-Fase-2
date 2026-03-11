package soat_fiap.siaes.interfaces.user.dto;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class MessageDTOTest {

    @Test
    void shouldCreateMessageDTO() {
        MessageDTO dto = new MessageDTO("Hello");
        assertEquals("Hello", dto.message());
    }
}
