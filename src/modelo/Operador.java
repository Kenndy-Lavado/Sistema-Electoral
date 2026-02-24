package modelo;

public class Operador extends Persona {
    private String username;
    private String password;

    public Operador(String nombres, String apellidos, String username, String password) {
        super(nombres, apellidos);
        this.username = username;
        this.password = password;
    }

    public String getUsername() { return username; }
    public boolean autenticar(String password) {
        return this.password.equals(password);
    }

    @Override
    public String mostrarDatos() {
        return super.verInfo() + "\nUsuario: " + username;
    }
}