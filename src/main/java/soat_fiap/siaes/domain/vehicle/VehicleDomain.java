package soat_fiap.siaes.domain.vehicle;

import java.time.Year;
import java.util.UUID;

public class VehicleDomain {

    private final UUID id;
    private String plate;
    private String brand;
    private String model;
    private int year;

    public VehicleDomain(UUID id, String plate, String brand, String model, int year) {
        this.id = id;
        setPlate(plate);
        this.brand = brand;
        this.model = model;
        setYear(year);
    }

    public VehicleDomain(String plate, String brand, String model, int year) {
        this(UUID.randomUUID(), plate, brand, model, year);
    }

    public static VehicleDomain restore(UUID id, String plate, String brand, String model, int year) {
        return new VehicleDomain(id, plate, brand, model, year);
    }

    public UUID getId() {return id;}
    public String getPlate() {return plate;}
    public String getBrand() {return brand;}
    public String getModel() {return model;}
    public int getYear() {return year;}

    public void setPlate(String plate) {
        if (plate == null) throw new IllegalArgumentException("Placa não pode ser nula");
        this.plate = formatPlate(plate);
    }

    public String formatPlate(String plate) {
        return plate.replace("-", "").toUpperCase();
    }

    public void setYear(int year) {
        int current = Year.now().getValue();
        if (year <= 0 || year > current + 1) {
            throw new IllegalArgumentException("Ano do veículo inválido");
        }
        this.year = year;
    }

    public void updateData(String plate, String brand, String model, int year) {
        setPlate(plate);
        this.brand = brand;
        this.model = model;
        setYear(year);
    }
}
