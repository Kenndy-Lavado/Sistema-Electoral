package modelo;

public class PartidoPolitico {
    private String nombre;
    private String sigla;
    private String logo; // ruta o nombre del archivo
    private String representanteLegal;

    public PartidoPolitico(String nombre, String sigla, String representanteLegal) {
        this.nombre = nombre;
        this.sigla = sigla;
        this.representanteLegal = representanteLegal;
        this.logo = "";
    }

    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }
    public String getSigla() { return sigla; }
    public void setSigla(String sigla) { this.sigla = sigla; }
    public String getLogo() { return logo; }
    public void setLogo(String logo) { this.logo = logo; }
    public String getRepresentanteLegal() { return representanteLegal; }
    public void setRepresentanteLegal(String representanteLegal) { this.representanteLegal = representanteLegal; }

    public String mostrarDatos() {
        return "Partido: " + nombre + " (" + sigla + ")\nRepresentante: " + representanteLegal;
    }
}