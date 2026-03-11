package soat_fiap.siaes.domain.serviceOrder;

import soat_fiap.siaes.domain.serviceOrder.enums.ServiceOrderStatus;

import java.time.Duration;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

public class ServiceOrderDomain {
    private UUID id;
    private UUID vehicleId;
    private UUID userId;
    private LocalDateTime startTime;
    private LocalDateTime endTime;
    private ServiceOrderStatus status;

    public ServiceOrderDomain(UUID userId, UUID vehicleId, ServiceOrderStatus status) {
        this.userId = userId;
        this.vehicleId = vehicleId;
        this.status = status;
        this.startTime = LocalDateTime.now();
    }

    public ServiceOrderDomain(UUID id, UUID vehicleId, UUID userId, LocalDateTime startTime, LocalDateTime endTime, ServiceOrderStatus status) {
        this.id = id;
        this.vehicleId = vehicleId;
        this.userId = userId;
        this.startTime = startTime;
        this.endTime = endTime;
        this.status = status;
    }

    public ServiceOrderDomain() {
    }

    public void updateStatus(ServiceOrderStatus newStatus) {
        if (newStatus == ServiceOrderStatus.FINALIZADA && endTime == null) {
            this.endTime = LocalDateTime.now();
        }
        this.status = newStatus;
    }

    public long getDurationMinutes() {
        var effectiveEnd = (endTime != null) ? endTime : LocalDateTime.now();
        return Duration.between(startTime, effectiveEnd).toMinutes();
    }

    public UUID getId() { return id; }
    public UUID getVehicleId() { return vehicleId; }
    public UUID getUserId() { return userId; }
    public LocalDateTime getStartTime() { return startTime; }
    public LocalDateTime getEndTime() { return endTime; }
    public ServiceOrderStatus getStatus() { return status; }
}
