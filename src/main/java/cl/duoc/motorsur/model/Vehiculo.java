package cl.duoc.motorsur.model;

public abstract class Vehiculo implements Mantenible {
    private String patente;
    private Propietario propietario;
    private String marca;
    private String modelo;
    private int anioFabricacion;
    private int kilometraje;
    private String estado;

    protected Vehiculo(String patente, Propietario propietario, String marca, String modelo,
                       int anioFabricacion, int kilometraje, String estado) {
        this.patente = patente;
        this.propietario = propietario;
        this.marca = marca;
        this.modelo = modelo;
        this.anioFabricacion = anioFabricacion;
        this.kilometraje = kilometraje;
        this.estado = estado;
    }

    public abstract int calcularCostoMantencion();

    public abstract String getTipo();

    public String getPatente() {
        return patente;
    }

    public void setPatente(String patente) {
        this.patente = patente;
    }

    public Propietario getPropietario() {
        return propietario;
    }

    public void setPropietario(Propietario propietario) {
        this.propietario = propietario;
    }

    public String getMarca() {
        return marca;
    }

    public void setMarca(String marca) {
        this.marca = marca;
    }

    public String getModelo() {
        return modelo;
    }

    public void setModelo(String modelo) {
        this.modelo = modelo;
    }

    public int getAnioFabricacion() {
        return anioFabricacion;
    }

    public void setAnioFabricacion(int anioFabricacion) {
        this.anioFabricacion = anioFabricacion;
    }

    public int getKilometraje() {
        return kilometraje;
    }

    public void setKilometraje(int kilometraje) {
        this.kilometraje = kilometraje;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }
}
