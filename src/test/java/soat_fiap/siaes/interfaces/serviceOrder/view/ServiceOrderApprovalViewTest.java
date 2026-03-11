package soat_fiap.siaes.interfaces.serviceOrder.view;

import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class ServiceOrderApprovalViewTest {

    @Test
    void shouldCreateServiceOrderApprovalView() {
        ServiceOrderApprovalView.UserView user = new ServiceOrderApprovalView.UserView("John Doe", "john@example.com");
        ServiceOrderApprovalView.VehicleView vehicle = new ServiceOrderApprovalView.VehicleView("ABC1234");
        ServiceOrderApprovalView.PartStockView partStock = new ServiceOrderApprovalView.PartStockView("Oil Filter");
        ServiceOrderApprovalView.SupplyView supply = new ServiceOrderApprovalView.SupplyView(
                partStock, 2, new BigDecimal("50.00"));
        ServiceOrderApprovalView.ServiceLaborView labor = new ServiceOrderApprovalView.ServiceLaborView(
                "Oil Change", new BigDecimal("100.00"));
        ServiceOrderApprovalView.ItemView item = new ServiceOrderApprovalView.ItemView(labor, List.of(supply));

        ServiceOrderApprovalView view = new ServiceOrderApprovalView(
                user,
                vehicle,
                "AGUARDANDO_APROVACAO",
                List.of(item),
                new BigDecimal("200.00"));

        assertNotNull(view);
        assertEquals("John Doe", view.user().name());
        assertEquals("john@example.com", view.user().email());
        assertEquals("ABC1234", view.vehicle().plate());
        assertEquals("AGUARDANDO_APROVACAO", view.orderStatusEnum());
        assertEquals(1, view.items().size());
        assertEquals(new BigDecimal("200.00"), view.grandTotal());
    }

    @Test
    void shouldCreateUserView() {
        ServiceOrderApprovalView.UserView user = new ServiceOrderApprovalView.UserView("Jane Smith",
                "jane@example.com");

        assertEquals("Jane Smith", user.name());
        assertEquals("jane@example.com", user.email());
    }

    @Test
    void shouldCreateVehicleView() {
        ServiceOrderApprovalView.VehicleView vehicle = new ServiceOrderApprovalView.VehicleView("XYZ9876");

        assertEquals("XYZ9876", vehicle.plate());
    }

    @Test
    void shouldCreateServiceLaborView() {
        ServiceOrderApprovalView.ServiceLaborView labor = new ServiceOrderApprovalView.ServiceLaborView(
                "Brake Repair",
                new BigDecimal("250.00"));

        assertEquals("Brake Repair", labor.description());
        assertEquals(new BigDecimal("250.00"), labor.laborCost());
    }

    @Test
    void shouldCreatePartStockView() {
        ServiceOrderApprovalView.PartStockView partStock = new ServiceOrderApprovalView.PartStockView("Brake Pads");

        assertEquals("Brake Pads", partStock.name());
    }

    @Test
    void shouldCreateSupplyView() {
        ServiceOrderApprovalView.PartStockView partStock = new ServiceOrderApprovalView.PartStockView("Air Filter");
        ServiceOrderApprovalView.SupplyView supply = new ServiceOrderApprovalView.SupplyView(
                partStock,
                3,
                new BigDecimal("30.00"));

        assertEquals("Air Filter", supply.partStock().name());
        assertEquals(3, supply.quantity());
        assertEquals(new BigDecimal("30.00"), supply.unitPrice());
    }

    @Test
    void shouldCreateItemView() {
        ServiceOrderApprovalView.ServiceLaborView labor = new ServiceOrderApprovalView.ServiceLaborView(
                "Tire Rotation",
                new BigDecimal("80.00"));
        ServiceOrderApprovalView.PartStockView partStock = new ServiceOrderApprovalView.PartStockView("Tire");
        ServiceOrderApprovalView.SupplyView supply = new ServiceOrderApprovalView.SupplyView(
                partStock, 4, new BigDecimal("120.00"));

        ServiceOrderApprovalView.ItemView item = new ServiceOrderApprovalView.ItemView(
                labor,
                List.of(supply));

        assertEquals("Tire Rotation", item.serviceLabor().description());
        assertEquals(1, item.supplies().size());
        assertEquals("Tire", item.supplies().get(0).partStock().name());
    }

    @Test
    void shouldHandleEmptyItemsList() {
        ServiceOrderApprovalView.UserView user = new ServiceOrderApprovalView.UserView("Test User", "test@test.com");
        ServiceOrderApprovalView.VehicleView vehicle = new ServiceOrderApprovalView.VehicleView("TEST123");

        ServiceOrderApprovalView view = new ServiceOrderApprovalView(
                user,
                vehicle,
                "RECEBIDA",
                List.of(),
                BigDecimal.ZERO);

        assertTrue(view.items().isEmpty());
        assertEquals(BigDecimal.ZERO, view.grandTotal());
    }

    @Test
    void shouldHandleMultipleItems() {
        ServiceOrderApprovalView.UserView user = new ServiceOrderApprovalView.UserView("Multi User", "multi@test.com");
        ServiceOrderApprovalView.VehicleView vehicle = new ServiceOrderApprovalView.VehicleView("MULTI123");

        ServiceOrderApprovalView.ServiceLaborView labor1 = new ServiceOrderApprovalView.ServiceLaborView(
                "Service 1", new BigDecimal("100.00"));
        ServiceOrderApprovalView.ServiceLaborView labor2 = new ServiceOrderApprovalView.ServiceLaborView(
                "Service 2", new BigDecimal("150.00"));

        ServiceOrderApprovalView.ItemView item1 = new ServiceOrderApprovalView.ItemView(labor1, List.of());
        ServiceOrderApprovalView.ItemView item2 = new ServiceOrderApprovalView.ItemView(labor2, List.of());

        ServiceOrderApprovalView view = new ServiceOrderApprovalView(
                user,
                vehicle,
                "EM_EXECUCAO",
                List.of(item1, item2),
                new BigDecimal("250.00"));

        assertEquals(2, view.items().size());
        assertEquals("Service 1", view.items().get(0).serviceLabor().description());
        assertEquals("Service 2", view.items().get(1).serviceLabor().description());
    }

    @Test
    void shouldVerifyRecordEquality() {
        ServiceOrderApprovalView.UserView user1 = new ServiceOrderApprovalView.UserView("Same User", "same@test.com");
        ServiceOrderApprovalView.UserView user2 = new ServiceOrderApprovalView.UserView("Same User", "same@test.com");

        assertEquals(user1, user2);
        assertEquals(user1.hashCode(), user2.hashCode());
    }

    @Test
    void shouldVerifyRecordToString() {
        ServiceOrderApprovalView.VehicleView vehicle = new ServiceOrderApprovalView.VehicleView("STR123");

        String toString = vehicle.toString();

        assertNotNull(toString);
        assertTrue(toString.contains("STR123"));
    }
}
