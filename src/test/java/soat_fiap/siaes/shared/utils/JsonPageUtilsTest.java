package soat_fiap.siaes.shared.utils;

import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

class JsonPageUtilsTest {

    @Test
    void shouldGetContentFromPage() throws Exception {
        String json = "{\"content\": [\"item1\", \"item2\"], \"pageable\": \"INSTANCE\"}";
        ObjectMapper objectMapper = new ObjectMapper();

        List<String> content = JsonPageUtils.getContentFromPage(objectMapper, json, String.class);

        assertNotNull(content);
        assertEquals(2, content.size());
        assertEquals("item1", content.get(0));
        assertEquals("item2", content.get(1));
    }
}
