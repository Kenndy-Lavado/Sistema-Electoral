package modelo;

public abstract class Persona {
    protected String nombres;
    protected String apellidos;

    public Persona() {
        nombres = "";
        apellidos = "";
    }

    public Persona(String nombres, String apellidos) {
        this.nombres = nombres;
        this.apellidos = apellidos;
    }

    public String getNombres() { return nombres; }
    public void setNombres(String nombres) { this.nombres = nombres; }
    public String getApellidos() { return apellidos; }
    public void setApellidos(String apellidos) { this.apellidos = apellidos; }

    // Método concreto que muestra la información básica
    public String verInfo() {
        return "Nombres: " + nombres + "\nApellidos: " + apellidos;
    }

    // Método abstracto que las subclases deben implementar
    public abstract String mostrarDatos();
}