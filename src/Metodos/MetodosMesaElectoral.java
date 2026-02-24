package Metodos;

import modelo.MesaElectoral;

public class MetodosMesaElectoral {
    private MesaElectoral[] mesas;
    private int totalMesas;

    public MetodosMesaElectoral(int capacidad) {
        mesas = new MesaElectoral[capacidad];
        totalMesas = 0;
    }

    public boolean agregar(MesaElectoral m) {
        if (totalMesas < mesas.length) {
            mesas[totalMesas] = m;
            totalMesas++;
            return true;
        }
        return false;
    }

    public int buscarPorCodigo(String codigo) {
        for (int i = 0; i < totalMesas; i++) {
            if (mesas[i].getCodigo().equals(codigo)) {
                return i;
            }
        }
        return -1;
    }

    public MesaElectoral getMesa(int pos) {
        if (pos >= 0 && pos < totalMesas) {
            return mesas[pos];
        }
        return null;
    }

    public boolean modificarCodigo(String codigoActual, String nuevoCodigo) {
        int pos = buscarPorCodigo(codigoActual);
        if (pos != -1) {
            // Como no hay setter para código, no podemos modificarlo directamente.
            // En un caso real, se podría agregar un setter en MesaElectoral.
            return false;
        }
        return false;
    }

    public boolean eliminar(String codigo) {
        int pos = buscarPorCodigo(codigo);
        if (pos == -1) return false;
        for (int i = pos; i < totalMesas - 1; i++) {
            mesas[i] = mesas[i + 1];
        }
        mesas[totalMesas - 1] = null;
        totalMesas--;
        return true;
    }

    public void listar() {
        if (totalMesas == 0) {
            System.out.println("No hay mesas registradas.");
            return;
        }
        for (int i = 0; i < totalMesas; i++) {
            System.out.println(mesas[i].mostrarDatos());
            System.out.println("-------------------");
        }
    }

    public int getTotalMesas() {
        return totalMesas;
    }

    public MesaElectoral[] getMesas() {
        return mesas;
    }
}