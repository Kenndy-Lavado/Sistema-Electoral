package Generaciondeinfomes;

import modelo.MesaElectoral;
import modelo.ActaElectoral;

public class ReporteMesaElectoral implements Reporte {
    private MesaElectoral mesa;

    public ReporteMesaElectoral(MesaElectoral mesa) {
        this.mesa = mesa;
    }

    @Override
    public void generarReporte() {
        System.out.println("=== REPORTE DE MESA ===");
        System.out.println("Código de mesa: " + mesa.getCodigo());
        System.out.println("Miembros:");
        for (int i = 0; i < mesa.getTotalMiembros(); i++) {
            System.out.println(" - " + mesa.getMiembros()[i].mostrarDatos());
        }
        ActaElectoral acta = mesa.getActa();
        if (acta != null) {
            System.out.println("Acta: " + acta.getNumeroActa());
            System.out.println("Votantes efectivos: " + acta.getTotalVotantesEfectivos());
            System.out.println("Blancos: " + acta.getVotosBlancos());
            System.out.println("Nulos: " + acta.getVotosNulos());
        } else {
            System.out.println("Sin acta registrada.");
        }
        System.out.println("========================");
    }
}