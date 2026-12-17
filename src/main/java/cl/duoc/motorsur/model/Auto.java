package cl.duoc.motorsur.model;

public class Auto extends Vehiculo {
    private int cantidadPuertas;
    private String combustible;

    public Auto(String patente, Propietario propietario, String marca, String modelo,
                int anioFabricacion, int kilometraje, String estado,
                int cantidadPuertas, String combustible) {
        super(patente, propietario, marca, modelo, anioFabricacion, kilometraje, estado);
        this.cantidadPuertas = cantidadPuertas;
        this.combustible = combustible;
    }

    @Override
    public int calcularCostoMantencion() {
        int costo = 45000;
        if ("diésel".equalsIgnoreCase(combustible) || "diesel".equalsIgnoreCase(combustible)) {
            costo += 12000;
        } else if ("eléctrico".equalsIgnoreCase(combustible) || "electrico".equalsIgnoreCase(combustible)) {
            costo -= 10000;
        }
        return costo;
    }

    @Override
    public String getTipo() {
        return "AUTO";
    }

    @Override
    public boolean requiereRevision() {
        return getKilometraje() >= 100000;
    }

    public int getCantidadPuertas() {
        return cantidadPuertas;
    }

    public void setCantidadPuertas(int cantidadPuertas) {
        this.cantidadPuertas = cantidadPuertas;
    }

    public String getCombustible() {
        return combustible;
    }

    public void setCombustible(String combustible) {
        this.combustible = combustible;
    }
}
