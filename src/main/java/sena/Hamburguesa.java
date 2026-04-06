package com.sena;

public class Hamburguesa {

    /// 1. ATRIBUTOS
    private String nombreCliente;
    private String tipoPan;
    private String tipoCarne;
    private int cantidadCarne;
    private boolean tieneQueso;
    private boolean tieneTocineta;
    private String tamano;
    private double precio; // Corregido: se quitó la palabra 'precio' repetida

    /// 2. CONSTRUCTOR (Faltaba asignar los valores con 'this')
    public Hamburguesa(String nombreCliente, String tipoPan, String tipoCarne, int cantidadCarne,
                       boolean tieneQueso, boolean tieneTocineta, String tamano, double precio) {
        this.nombreCliente = nombreCliente;
        this.tipoPan = tipoPan;
        this.tipoCarne = tipoCarne;
        this.cantidadCarne = cantidadCarne;
        this.tieneQueso = tieneQueso;
        this.tieneTocineta = tieneTocineta;
        this.tamano = tamano;
        this.precio = precio;
    }

    /// 3. GETTERS
    public String getNombreCliente() {
        return nombreCliente;
    }

    public String getTipoPan() { // Corregido: era getTipoPan, no tiempoPan
        return tipoPan;
    }

    public String getTipoCarne() {
        return tipoCarne; // Corregido: faltaba ';'
    }

    public int getCantidadCarne() {
        return cantidadCarne;
    }

    public boolean isTieneQueso() {
        return tieneQueso;
    }

    public boolean isTieneTocineta() {
        return tieneTocineta;
    }

    public String getTamano() {
        return tamano;
    }

    public double getPrecio() {
        return precio;
    }

    /// 4. SETTERS CON VALIDACIONES
    public void setNombreCliente(String nombreCliente) {
        if (nombreCliente == null || nombreCliente.trim().isEmpty()) {
            throw new IllegalArgumentException("El nombre del cliente no puede estar vacío");
        }
        this.nombreCliente = nombreCliente; // Corregido: faltaba ';'
    }

    public void setTipoPan(String tipoPan) {
        if (tipoPan == null || tipoPan.trim().isEmpty()) { // Corregido: faltaba comparar con null
            throw new IllegalArgumentException("El tipo de pan no puede estar vacío");
        }
        this.tipoPan = tipoPan; // Corregido: faltaba ';'
    }

    public void setTipoCarne(String tipoCarne) {
        if (tipoCarne == null || tipoCarne.trim().isEmpty()) {
            throw new IllegalArgumentException("El tipo de carne no puede estar vacío");
        }
        this.tipoCarne = tipoCarne; // Corregido: faltaba ';'
    }

    public void setCantidadCarne(int cantidadCarne) { // Corregido: el tipo debe ser int, no String
        if (cantidadCarne <= 0) {
            throw new IllegalArgumentException("La cantidad de carne debe ser mayor que 0");
        }
        this.cantidadCarne = cantidadCarne;
    }

    public void setTamano(String tamano) { // Corregido: toda esta lógica debe ir DENTRO de un método
        if (tamano == null || tamano.trim().isEmpty()) {
            throw new IllegalArgumentException("El tamaño no puede estar vacío");
        }

        String tamanoNormalizado = tamano.trim().toLowerCase();

        // Corregido: es .equals(), no .equiles()
        if (!tamanoNormalizado.equals("pequeña") && !tamanoNormalizado.equals("mediana") && !tamanoNormalizado.equals("grande")) {
            throw new IllegalArgumentException("El tamaño debe ser: pequeña, mediana o grande");
        }

        this.tamano = tamanoNormalizado;
    }

    /// 5. MÉTODO PARA MOSTRAR INFORMACIÓN
    public void mostrarInformacion() {
        System.out.println("========================================");
        System.out.println("Pedido para: " + nombreCliente);
        System.out.println("Tipo de pan: " + tipoPan);
        System.out.println("Tipo de carne: " + tipoCarne);
        System.out.println("Cantidad de carnes: " + cantidadCarne); // Corregido: faltaba la variable
        System.out.println("Tiene queso: " + (tieneQueso ? "si" : "no"));
        System.out.println("Tamaño: " + tamano);
        System.out.println("Precio: " + precio);
        System.out.println("==========================================");
    }
}