package Pruebas;

import modelo.*;
import Metodos.*;

public class PruebaDeModelo {
    public static void main(String[] args) {
        System.out.println("=== PRUEBA INTEGRAL DEL MODELO ===\n");

        // 1. Probar PartidoPolitico y MetodoPartidoPolitico
        MetodoGestionPartidoPolitico mpp = new MetodoGestionPartidoPolitico(10);
        PartidoPolitico p1 = new PartidoPolitico("Partido Rojo", "PR", "Carlos López");
        PartidoPolitico p2 = new PartidoPolitico("Partido Azul", "PA", "Marta Sánchez");
        mpp.agregar(p1);
        mpp.agregar(p2);
        System.out.println("Partidos registrados:");
        mpp.listar();

        // 2. Probar Candidato y MetodoCandidato
        MetodosCandidatos mc = new MetodosCandidatos(10);
        Candidato c1 = new Candidato("Juan", "Perez", "11111111", p1);
        Candidato c2 = new Candidato("María", "Lopez", "22222222", p2);
        Candidato c3 = new Candidato("Pedro", "Gómez", "33333333", null);
        mc.agregar(c1);
        mc.agregar(c2);
        mc.agregar(c3);
        System.out.println("\nCandidatos registrados:");
        mc.listar();

        // 3. Probar MiembroDeMesa y MetodoMiembroDeMesa
        MetodosMiembroDeMesa mmm = new MetodosMiembroDeMesa(10);
        MiembroDeMesa m1 = new MiembroDeMesa("Ana", "Torres", "presidente");
        MiembroDeMesa m2 = new MiembroDeMesa("Luis", "Flores", "secretario");
        mmm.agregar(m1);
        mmm.agregar(m2);
        System.out.println("\nMiembros de mesa registrados:");
        mmm.listar();

        // 4. Probar MesaElectoral y MetodoMesaElectoral
        MetodosMesaElectoral mme = new MetodosMesaElectoral(10);
        MesaElectoral mesa1 = new MesaElectoral("M001");
        MesaElectoral mesa2 = new MesaElectoral("M002");
        mesa1.agregarMiembro(m1);
        mesa1.agregarMiembro(m2);
        mme.agregar(mesa1);
        mme.agregar(mesa2);
        System.out.println("\nMesas registradas:");
        mme.listar();

        // 5. Probar ActaElectoral
        ActaElectoral acta1 = new ActaElectoral("A001", mesa1);
        acta1.setTitulo("Acta de mesa 1");
        acta1.setFecha("23/02/2026");
        acta1.setHora("10:00");
        acta1.setLugar("Local A");
        acta1.setTotalVotantesRegistrados(100);
        acta1.setTotalVotantesEfectivos(95);
        acta1.setVotosBlancos(3);
        acta1.setVotosNulos(2);
        acta1.setObservaciones("Todo normal");
        acta1.agregarMiembroMesa("Ana Torres");
        acta1.agregarFirma("Firma digital");
        mesa1.setActa(acta1);

        System.out.println("\nActa de mesa 1:");
        System.out.println(acta1.mostrarDatos());

        // 6. Probar Eleccion y MetodoEleccion
        MetodosEleccion me = new MetodosEleccion(10);
        Eleccion elec1 = new Eleccion("23/02/2026", "Municipal", 10, 5);
        elec1.agregarCandidato(c1);
        elec1.agregarCandidato(c2);
        elec1.agregarMesa(mesa1);
        elec1.agregarMesa(mesa2);
        me.agregar(elec1);
        System.out.println("\nElecciones registradas:");
        me.listar();

        // 7. Probar eliminación
        System.out.println("\nEliminando candidato con DNI 22222222...");
        mc.eliminar("22222222");
        System.out.println("Candidatos después de eliminar:");
        mc.listar();

        System.out.println("\n=== PRUEBA FINALIZADA ===");
    }
}