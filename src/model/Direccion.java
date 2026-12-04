package model;

public class Direccion {
    private String direccion;
    private int numeracion;
    private String comuna;
    private String region;

    public Direccion() {
    }

    @Override
    public String toString() {
        return "Direccion{" +
                "direccion='" + direccion +
                "\n numeracion=" + numeracion +
                "\n comuna=" + comuna +
                "\n region='" + region ;
    }

    public String getDireccion() {
        return direccion;
    }

    public void setDireccion(String direccion) {
        this.direccion = direccion;
    }

    public int getNumeracion() {
        return numeracion;
    }

    public void setNumeracion(int numeracion) {
        this.numeracion = numeracion;
    }

    public String getComuna() {
        return comuna;
    }

    public void setComuna(String comuna) {
        this.comuna = comuna;
    }

    public String getRegion() {
        return region;
    }

    public void setRegion(String region) {
        this.region = region;
    }
}
