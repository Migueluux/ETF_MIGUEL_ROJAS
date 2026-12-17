package cl.duoc.motorsur.model;

public class Motocicleta extends Vehiculo {
    private int cilindrada;
    private String tipoUso;

    public Motocicleta(String patente, Propietario propietario, String marca, String modelo,
                       int anioFabricacion, int kilometraje, String estado,
                       int cilindrada, String tipoUso) {
        super(patente, propietario, marca, modelo, anioFabricacion, kilometraje, estado);
        this.cilindrada = cilindrada;
        this.tipoUso = tipoUso;
    }

    @Override
    public int calcularCostoMantencion() {
        int costo = 28000;
        if (cilindrada > 250) {
            costo += 7000;
        }
        return costo;
    }

    @Override
    public String getTipo() {
        return "MOTOCICLETA";
    }

    @Override
    public boolean requiereRevision() {
        return getKilometraje() >= 30000 || cilindrada > 1000;
    }

    public int getCilindrada() {
        return cilindrada;
    }

    public void setCilindrada(int cilindrada) {
        this.cilindrada = cilindrada;
    }

    public String getTipoUso() {
        return tipoUso;
    }

    public void setTipoUso(String tipoUso) {
        this.tipoUso = tipoUso;
    }
}
