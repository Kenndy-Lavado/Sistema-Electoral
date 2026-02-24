package modelo;

public class Eleccion {
    private String fecha;
    protected String tipo; // municipal, nacional, referéndum
    private Candidato[] candidatos;
    private int totalCandidatos;
    private MesaElectoral[] mesas;
    private int totalMesas;

    public Eleccion(String fecha, String tipo, int maxCandidatos, int maxMesas) {
        this.fecha = fecha;
        this.tipo = tipo;
        this.candidatos = new Candidato[maxCandidatos];
        this.totalCandidatos = 0;
        this.mesas = new MesaElectoral[maxMesas];
        this.totalMesas = 0;
    }

    public void agregarCandidato(Candidato c) {
        if (totalCandidatos < candidatos.length) {
            candidatos[totalCandidatos++] = c;
        }
    }

    public void agregarMesa(MesaElectoral m) {
        if (totalMesas < mesas.length) {
            mesas[totalMesas++] = m;
        }
    }

    public String getFecha() { return fecha; }
    public String getTipo() { return tipo; }
    public Candidato[] getCandidatos() { return candidatos; }
    public int getTotalCandidatos() { return totalCandidatos; }
    public MesaElectoral[] getMesas() { return mesas; }
    public int getTotalMesas() { return totalMesas; }

    public String mostrarDatos() {
        StringBuilder sb = new StringBuilder();
        sb.append("Elección: ").append(tipo).append(" - ").append(fecha).append("\n");
        sb.append("Candidatos:\n");
        for (int i = 0; i < totalCandidatos; i++) {
            sb.append(candidatos[i].mostrarDatos()).append("\n");
        }
        return sb.toString();
    }
}