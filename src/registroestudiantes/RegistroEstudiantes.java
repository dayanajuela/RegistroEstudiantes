/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package registroestudiantes;
import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;
/**
 *
 * @author Dayana Juela
 */

public class RegistroEstudiantes {
    public static void main(String[] args) {
        // 1. Creación de la colección (Diccionario/Map)
        Map<String, Double> registroNotas = new HashMap<>();
        Scanner sc = new Scanner(System.in);
        int opcion;

        System.out.println("Sistema de Gestión de Notas");

        do {
      System.out.println("\n1. Agregar estudiante\n2. Mostrar todos\n3. Buscar nota\n4. Salir");
      System.out.print("Seleccione una opción: ");
      opcion = sc.nextInt();
      sc.nextLine(); // Limpiar el buffer

      switch (opcion) {
     case 1:
      System.out.print("Nombre del estudiante: ");
      String nombre = sc.nextLine();
      System.out.print("Nota final: ");
      double nota = sc.nextDouble();
      registroNotas.put(nombre, nota);
      System.out.println("Datos guardados correctamente.");
       break;

      case 2:
        if (registroNotas.isEmpty()) {
        System.out.println("El registro está vacío.");
         } else {
        System.out.println("\n Lista de Estudiantes");
        for (Map.Entry<String, Double> entry : registroNotas.entrySet()) {
        System.out.println("Estudiante: " + entry.getKey() + " | Nota: " + entry.getValue());
         }
         }
        break;

       case 3:
        System.out.print("Ingrese el nombre a buscar: ");
        String buscar = sc.nextLine();
        if (registroNotas.containsKey(buscar)) {
        System.out.println("La nota de " + buscar + " es: " + registroNotas.get(buscar));
         } else {
        System.out.println("Estudiante no encontrado.");
         }
         break;
            }
        } while (opcion != 4);

        System.out.println("Programa finalizado.");
        sc.close();
    }
}