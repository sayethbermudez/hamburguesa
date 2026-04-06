package com.sena;

/**
 * Hello world!
 * Clase principal para probar el funcionamiento de las Hamburguesas
 */
public class App { // Corregido: 'App' con mayúscula para seguir la convención

    public static void main(String[] args) { // Corregido: Faltaba 'String[] args'

        // 1. Crear objetos (Corregido: los tamaños van entre comillas "")
        com.sena.Hamburguesa hamburguesa1 = new com.sena.Hamburguesa("Carlos", "Arabe", "Res", 1, true, false, "mediana", 18000);
        com.sena.Hamburguesa hamburguesa2 = new com.sena.Hamburguesa("Andrea", "Ajonjoli", "Pollo", 2, true, true, "grande", 26000);

        // 2. Mostrar información inicial
        System.out.println("--- INFORMACION INICIAL ---");
        hamburguesa1.mostrarInformacion();
        hamburguesa2.mostrarInformacion();

        // 3. Modificar datos (Corregido: se quita el nombre del parámetro como 'tipoPan:')
        System.out.println("\n--- ACTUALIZANDO PEDIDO 1 ---");
        hamburguesa1.setTipoPan("Integral");
        hamburguesa1.setCantidadCarne(3);

        // Asumiendo que agregaste setPrecio en la clase anterior
        // hamburguesa1.setPrecio(35000);

        // 4. Ver cambios
        System.out.println("Nuevo pan: " + hamburguesa1.getTipoPan());
        System.out.println("Nueva cantidad de carne: " + hamburguesa1.getCantidadCarne());

        // 5. Mostrar información actualizada
        hamburguesa1.mostrarInformacion();
    }
}
