package org.example;

public class ComidaFactory {

    public static ComidaChilena crearComida(String tipo) {
        switch (tipo.toLowerCase()) {
            case "empanada":
                return new Empanada();
            case "pastel":
                return new PastelDeChoclo();
            case "cazuela":
                return new Cazuela();
            default:
                throw new IllegalArgumentException("Comida chilena no reconocida: " + tipo);
        }
    }
}
