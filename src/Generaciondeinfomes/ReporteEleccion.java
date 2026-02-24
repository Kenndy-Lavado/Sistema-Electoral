package Generaciondeinfomes;

import modelo.Eleccion;
import modelo.MesaElectoral;
import modelo.ActaElectoral;

public class ReporteEleccion implements Reporte {
    private Eleccion eleccion;

    public ReporteEleccion(Eleccion eleccion) {
        this.eleccion = eleccion;
    }

    @Override
    public void generarReporte() {
        System.out.println("=== REPORTE DE ELECCIÓN ===");
        System.out.println("Tipo: " + eleccion.getTipo());
        System.out.println("Fecha: " + eleccion.getFecha());
        System.out.println("Candidatos inscritos: " + eleccion.getTotalCandidatos());
        int totalVotantes = 0, totalBlancos = 0, totalNulos = 0;
        MesaElectoral[] mesas = eleccion.getMesas();
        for (int i = 0; i < eleccion.getTotalMesas(); i++) {
            ActaElectoral acta = mesas[i].getActa();
            if (acta != null) {
                totalVotantes += acta.getTotalVotantesEfectivos();
                totalBlancos += acta.getVotosBlancos();
                totalNulos += acta.getVotosNulos();
            }
        }
        System.out.println("Total votantes: " + totalVotantes);
        System.out.println("Votos blancos: " + totalBlancos);
        System.out.println("Votos nulos: " + totalNulos);
        System.out.println("===========================");
    }
}