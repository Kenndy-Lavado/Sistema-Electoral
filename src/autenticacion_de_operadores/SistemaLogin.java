package autenticacion_de_operadores;

import modelo.Operador;

public class SistemaLogin {
    private Operador[] operadores;
    private int totalOperadores;
    private Operador operadorActual;

    public SistemaLogin(int capacidad) {
        operadores = new Operador[capacidad];
        totalOperadores = 0;
        operadorActual = null;
    }

    public void registrarOperador(Operador op) {
        if (totalOperadores < operadores.length) {
            operadores[totalOperadores] = op;
            totalOperadores++;
        } else {
            System.out.println("No se pueden registrar más operadores. Capacidad máxima alcanzada.");
        }
    }

    public boolean login(String username, String password) {
        for (int i = 0; i < totalOperadores; i++) {
            if (operadores[i].getUsername().equals(username) && operadores[i].autenticar(password)) {
                operadorActual = operadores[i];
                return true;
            }
        }
        return false;
    }

    public void logout() {
        operadorActual = null;
    }

    public Operador getOperadorActual() {
        return operadorActual;
    }

    public boolean haySesion() {
        return operadorActual != null;
    }

    // Método adicional para listar operadores (opcional)
    public void listarOperadores() {
        System.out.println("=== Lista de Operadores ===");
        for (int i = 0; i < totalOperadores; i++) {
            System.out.println(operadores[i].mostrarDatos());
            System.out.println("---------------------------");
        }
    }
}
