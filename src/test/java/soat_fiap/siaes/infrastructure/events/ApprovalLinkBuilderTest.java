package soat_fiap.siaes.infrastructure.events;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.test.util.ReflectionTestUtils;

import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;

class ApprovalLinkBuilderTest {

    private ApprovalLinkBuilder approvalLinkBuilder;

    @BeforeEach
    void setUp() {
        approvalLinkBuilder = new ApprovalLinkBuilder();
    }

    @Test
    void shouldBuildApprovalLinkWithCorrectFormat() {
        // Arrange
        String baseUrl = "http://localhost:8080";
        UUID serviceOrderId = UUID.randomUUID();
        String token = "abc123token";

        ReflectionTestUtils.setField(approvalLinkBuilder, "baseUrl", baseUrl);

        // Act
        String link = approvalLinkBuilder.build(serviceOrderId, token);

        // Assert
        assertNotNull(link);
        assertTrue(link.startsWith(baseUrl));
        assertTrue(link.contains("/client/service-orders/approval"));
        assertTrue(link.contains("token=" + token));
        assertEquals(baseUrl + "/client/service-orders/approval?token=" + token, link);
    }

    @Test
    void shouldBuildLinkWithDifferentBaseUrls() {
        // Arrange
        String baseUrl = "https://production.example.com";
        UUID serviceOrderId = UUID.randomUUID();
        String token = "prodToken123";

        ReflectionTestUtils.setField(approvalLinkBuilder, "baseUrl", baseUrl);

        // Act
        String link = approvalLinkBuilder.build(serviceOrderId, token);

        // Assert
        assertEquals(baseUrl + "/client/service-orders/approval?token=" + token, link);
    }

    @Test
    void shouldBuildLinkWithBaseUrlWithoutTrailingSlash() {
        // Arrange
        String baseUrl = "http://localhost:8080";
        UUID serviceOrderId = UUID.randomUUID();
        String token = "token456";

        ReflectionTestUtils.setField(approvalLinkBuilder, "baseUrl", baseUrl);

        // Act
        String link = approvalLinkBuilder.build(serviceOrderId, token);

        // Assert
        assertFalse(link.contains("//client"));
        assertEquals(baseUrl + "/client/service-orders/approval?token=" + token, link);
    }

    @Test
    void shouldBuildLinkWithSpecialCharactersInToken() {
        // Arrange
        String baseUrl = "http://localhost:8080";
        UUID serviceOrderId = UUID.randomUUID();
        String token = "token-with-special_chars.123";

        ReflectionTestUtils.setField(approvalLinkBuilder, "baseUrl", baseUrl);

        // Act
        String link = approvalLinkBuilder.build(serviceOrderId, token);

        // Assert
        assertTrue(link.contains("token=" + token));
    }

    @Test
    void shouldBuildLinkWithDifferentServiceOrderIds() {
        // Arrange
        String baseUrl = "http://localhost:8080";
        UUID serviceOrderId1 = UUID.randomUUID();
        UUID serviceOrderId2 = UUID.randomUUID();
        String token = "sameToken";

        ReflectionTestUtils.setField(approvalLinkBuilder, "baseUrl", baseUrl);

        // Act
        String link1 = approvalLinkBuilder.build(serviceOrderId1, token);
        String link2 = approvalLinkBuilder.build(serviceOrderId2, token);

        // Assert
        // Both links should have the same format (serviceOrderId is not used in current
        // implementation)
        assertEquals(link1, link2);
    }

    @Test
    void shouldBuildLinkWithEmptyToken() {
        // Arrange
        String baseUrl = "http://localhost:8080";
        UUID serviceOrderId = UUID.randomUUID();
        String token = "";

        ReflectionTestUtils.setField(approvalLinkBuilder, "baseUrl", baseUrl);

        // Act
        String link = approvalLinkBuilder.build(serviceOrderId, token);

        // Assert
        assertEquals(baseUrl + "/client/service-orders/approval?token=", link);
    }

    @Test
    void shouldBuildLinkWithLongToken() {
        // Arrange
        String baseUrl = "http://localhost:8080";
        UUID serviceOrderId = UUID.randomUUID();
        String token = "a".repeat(500); // Very long token

        ReflectionTestUtils.setField(approvalLinkBuilder, "baseUrl", baseUrl);

        // Act
        String link = approvalLinkBuilder.build(serviceOrderId, token);

        // Assert
        assertTrue(link.contains("token=" + token));
        assertEquals(baseUrl + "/client/service-orders/approval?token=" + token, link);
    }
}
