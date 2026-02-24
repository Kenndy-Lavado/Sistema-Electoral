package modelo;

public class MiembroDeMesa extends Persona {
    private String tipo; // presidente, secretario, vocal

        public MiembroDeMesa(String tipo, String nombres, String apellidos) {
            super(nombres, apellidos);
            this.tipo = tipo;
        }
    

    public void setTipo(String tipo) {
        if (tipo == null || tipo.trim().isEmpty()) {
            throw new IllegalArgumentException("El tipo no puede estar vacío");
        }
        String t = tipo.toLowerCase();
        if (t.equals("presidente") || t.equals("secretario") || t.equals("vocal")) {
            this.tipo = tipo;
        } else {
            throw new IllegalArgumentException("Tipo inválido. Debe ser presidente, secretario o vocal");
        }
    }

    public String getTipo() { return tipo; }

    @Override
    public String mostrarDatos() {
        return super.verInfo() + "\nTipo: " + tipo;
    }
}