package cl.duoc.motorsur.model;

public class Camion extends Vehiculo {
    private double capacidadCarga;
    private int cantidadEjes;

    public Camion(String patente, Propietario propietario, String marca, String modelo,
                  int anioFabricacion, int kilometraje, String estado,
                  double capacidadCarga, int cantidadEjes) {
        super(patente, propietario, marca, modelo, anioFabricacion, kilometraje, estado);
        this.capacidadCarga = capacidadCarga;
        this.cantidadEjes = cantidadEjes;
    }

    @Override
    public int calcularCostoMantencion() {
        return 80000 + (15000 * cantidadEjes);
    }

    @Override
    public String getTipo() {
        return "CAMION";
    }

    @Override
    public boolean requiereRevision() {
        return getKilometraje() >= 150000 || cantidadEjes >= 6;
    }

    public double getCapacidadCarga() {
        return capacidadCarga;
    }

    public void setCapacidadCarga(double capacidadCarga) {
        this.capacidadCarga = capacidadCarga;
    }

    public int getCantidadEjes() {
        return cantidadEjes;
    }

    public void setCantidadEjes(int cantidadEjes) {
        this.cantidadEjes = cantidadEjes;
    }
}
