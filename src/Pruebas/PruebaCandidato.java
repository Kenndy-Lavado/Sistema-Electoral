package Pruebas;

import modelo.Candidato;
import modelo.PartidoPolitico;

public class PruebaCandidato {
    public static void main(String[] args) {
        System.out.println("=== PRUEBA DE CANDIDATO ===\n");

        // Crear un partido político
        PartidoPolitico pp = new PartidoPolitico("Partido A", "PA", "Juan Pérez");

        // Crear candidato
        Candidato c1 = new Candidato("Ana", "García", "12345678", pp);
        Candidato c2 = new Candidato("Luis", "Martínez", "87654321", null);

        // Mostrar datos iniciales
        System.out.println("Candidato 1:");
        System.out.println(c1.mostrarDatos());
        System.out.println("\nCandidato 2:");
        System.out.println(c2.mostrarDatos());

        // Probar suma de votos
        c1.sumarVoto();
        c1.sumarVoto();
        c1.sumarVotoPreferencial();
        c2.sumarVoto();

        System.out.println("\nDespués de votos:");
        System.out.println("Candidato 1 votos: " + c1.getVotos() + ", preferenciales: " + c1.getVotosPreferenciales());
        System.out.println("Candidato 2 votos: " + c2.getVotos());

        // Probar getters
        System.out.println("\nDNI Candidato 1: " + c1.getDni());
        System.out.println("Partido Candidato 1: " + c1.getPartido().getNombre());
    }
}