package modelo;

public class ActaElectoral {
    private String numeroActa;
    private String titulo;
    private String fecha;
    private String hora;
    private String lugar;
    private MesaElectoral mesa;
    private int totalVotantesRegistrados;
    private int totalVotantesEfectivos;
    private int votosBlancos;
    private int votosNulos;
    private String observaciones;
    private String firmas;
    private String sello;

    // Arreglos para miembros de mesa y firmas (como Strings para guardar el dato en el momento)
    private String[] miembrosMesa;
    private int totalMiembros;
    private String[] arregloFirmas;
    private int totalFirmas;

    public ActaElectoral(String numeroActa, MesaElectoral mesa) {
        this.numeroActa = numeroActa;
        this.mesa = mesa;
        this.titulo = "";
        this.fecha = "";
        this.hora = "";
        this.lugar = "";
        this.totalVotantesRegistrados = 0;
        this.totalVotantesEfectivos = 0;
        this.votosBlancos = 0;
        this.votosNulos = 0;
        this.observaciones = "";
        this.firmas = "";
        this.sello = "";

        this.miembrosMesa = new String[5];
        this.totalMiembros = 0;
        this.arregloFirmas = new String[5];
        this.totalFirmas = 0;
    }

    // Métodos para agregar miembros y firmas (como String, porque se copian en el acta)
    public void agregarMiembroMesa(String nombreMiembro) {
        if (totalMiembros < miembrosMesa.length) {
            miembrosMesa[totalMiembros++] = nombreMiembro;
        }
    }

    public void agregarFirma(String firma) {
        if (totalFirmas < arregloFirmas.length) {
            arregloFirmas[totalFirmas++] = firma;
        }
    }

    // Getters y setters para todos los atributos
    public String getNumeroActa() { return numeroActa; }
    public String getTitulo() { return titulo; }
    public void setTitulo(String titulo) { this.titulo = titulo; }
    public String getFecha() { return fecha; }
    public void setFecha(String fecha) { this.fecha = fecha; }
    public String getHora() { return hora; }
    public void setHora(String hora) { this.hora = hora; }
    public String getLugar() { return lugar; }
    public void setLugar(String lugar) { this.lugar = lugar; }
    public MesaElectoral getMesa() { return mesa; }
    public int getTotalVotantesRegistrados() { return totalVotantesRegistrados; }
    public void setTotalVotantesRegistrados(int total) { this.totalVotantesRegistrados = total; }
    public int getTotalVotantesEfectivos() { return totalVotantesEfectivos; }
    public void setTotalVotantesEfectivos(int total) { this.totalVotantesEfectivos = total; }
    public int getVotosBlancos() { return votosBlancos; }
    public void setVotosBlancos(int vb) { this.votosBlancos = vb; }
    public int getVotosNulos() { return votosNulos; }
    public void setVotosNulos(int vn) { this.votosNulos = vn; }
    public String getObservaciones() { return observaciones; }
    public void setObservaciones(String obs) { this.observaciones = obs; }
    public String getFirmas() { return firmas; }
    public void setFirmas(String firmas) { this.firmas = firmas; }
    public String getSello() { return sello; }
    public void setSello(String sello) { this.sello = sello; }
    public String[] getMiembrosMesa() { return miembrosMesa; }
    public int getTotalMiembros() { return totalMiembros; }
    public String[] getArregloFirmas() { return arregloFirmas; }
    public int getTotalFirmas() { return totalFirmas; }

    public String mostrarDatos() {
        StringBuilder sb = new StringBuilder();
        sb.append("Acta N°: ").append(numeroActa).append("\n");
        sb.append("Título: ").append(titulo).append("\n");
        sb.append("Fecha: ").append(fecha).append(" ").append(hora).append("\n");
        sb.append("Lugar: ").append(lugar).append("\n");
        sb.append("Mesa: ").append(mesa.getCodigo()).append("\n");
        sb.append("Votantes registrados: ").append(totalVotantesRegistrados).append("\n");
        sb.append("Votantes efectivos: ").append(totalVotantesEfectivos).append("\n");
        sb.append("Blancos: ").append(votosBlancos).append("\n");
        sb.append("Nulos: ").append(votosNulos).append("\n");
        sb.append("Observaciones: ").append(observaciones).append("\n");
        sb.append("Firmas: ").append(firmas).append("\n");
        sb.append("Sello: ").append(sello).append("\n");
        return sb.toString();
    }
}