package modelo;

public class Candidato extends Persona {
    private String dni;
    private PartidoPolitico partido;
    private int votos;
    private int votosPreferenciales;
//Constructor
    public Candidato() {
        super();
        dni = "";
        partido = null;
        votos = 0;
        votosPreferenciales = 0;
    }
//Constructor con parametros
    public Candidato(String nombres, String apellidos, String dni, PartidoPolitico partido) {
        super(nombres, apellidos);
        this.dni = dni;
        this.partido = partido;
        votos = 0;
        votosPreferenciales = 0;
    }

    public void sumarVoto() { votos++; }
    public void sumarVotoPreferencial() { votosPreferenciales++; }
    public int getVotos() { return votos; }
    public int getVotosPreferenciales() { return votosPreferenciales; }
    public String getDni() { return dni; }
    public PartidoPolitico getPartido() { return partido; }
    public void setPartido(PartidoPolitico partido) { this.partido = partido; }

    @Override
    public String mostrarDatos() {
        String infoPartido = (partido != null) ? partido.getNombre() : "Sin partido";
        return super.verInfo() + "\nDNI: " + dni + "\nPartido: " + infoPartido +
               "\nVotos: " + votos + "\nVotos Preferenciales: " + votosPreferenciales;
    }

}
