package modelo;

public class MesaElectoral {
    private String codigo;
    private MiembroDeMesa[] miembros;
    private int totalMiembros;
    private ActaElectoral acta;

    public MesaElectoral(String codigo) {
        this.codigo = codigo;
        miembros = new MiembroDeMesa[3];
        totalMiembros = 0;
        acta = null;
    }

    public void agregarMiembro(MiembroDeMesa m) {
        if (totalMiembros < miembros.length) {
            miembros[totalMiembros++] = m;
        }
    }

    public String getCodigo() { return codigo; }
    public MiembroDeMesa[] getMiembros() { return miembros; }
    public int getTotalMiembros() { return totalMiembros; }
    public ActaElectoral getActa() { return acta; }
    public void setActa(ActaElectoral acta) { this.acta = acta; }

    public String mostrarDatos() {
        StringBuilder sb = new StringBuilder();
        sb.append("Mesa: ").append(codigo).append("\nMiembros:\n");
        for (int i = 0; i < totalMiembros; i++) {
            sb.append(miembros[i].mostrarDatos()).append("\n");
        }
        if (acta != null) {
            sb.append("Acta: ").append(acta.getNumeroActa());
        } else {
            sb.append("Sin acta asignada");
        }
        return sb.toString();
    }
}