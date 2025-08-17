import java.util.Scanner;

/**
 * Trabajo Práctico 2 - Programación Estructurada
 * 
 * Esta clase implementa 13 ejercicios resueltos para el trabajo práctico
 * número 2 de la materia de programación 2
 * 
 * @author Lautaro Cejas
 * @version 1.0
 * @since 2025
 */
public class TrabajoPractico2 {
    
    /**
     * Variable global que representa el porcentaje de descuento especial (10%)
     * utilizada en el ejercicio 11.
     */
    private static final double DESCUENTO_ESPECIAL = 0.10;
    
    /**
     * Método principal que presenta un menú interactivo para ejecutar
     * cada uno de los 13 ejercicios del trabajo práctico.
     * 
     * @param args Argumentos de línea de comandos (no utilizados)
     */
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int opcion;
        
        do {
            System.out.println("\n=== TRABAJO PRÁCTICO 2 - PROGRAMACIÓN ESTRUCTURADA ===");
            System.out.println("1. Verificación de Año Bisiesto");
            System.out.println("2. Mayor de Tres Números");
            System.out.println("3. Clasificación de Edad");
            System.out.println("4. Calculadora de Descuento por Categoría");
            System.out.println("5. Suma de Números Pares");
            System.out.println("6. Contador de Positivos, Negativos y Ceros");
            System.out.println("7. Validación de Nota");
            System.out.println("8. Cálculo del Precio Final");
            System.out.println("9. Costo de Envío y Total de Compra");
            System.out.println("10. Actualización de Stock");
            System.out.println("11. Cálculo de Descuento Especial");
            System.out.println("12. Array de Precios");
            System.out.println("13. Array con Recursividad");
            System.out.println("0. Salir");
            System.out.print("Seleccione un ejercicio: ");
            
            opcion = scanner.nextInt();
            
            switch (opcion) {
                case 0: System.out.println("¡Hasta luego!"); break;
                case 1: ejercicio1(scanner); break;
                case 2: ejercicio2(scanner); break;
                case 3: ejercicio3(scanner); break;
                case 4: ejercicio4(scanner); break;
                case 5: ejercicio5(scanner); break;
                case 6: ejercicio6(scanner); break;
                case 7: ejercicio7(scanner); break;
                case 8: ejercicio8(scanner); break;
                case 9: ejercicio9(scanner); break;
                case 10: ejercicio10(scanner); break;
                case 11: ejercicio11(scanner); break;
                case 12: ejercicio12(); break;
                case 13: ejercicio13(); break;
                default: System.out.println("Opción inválida");
            }
        } while (opcion != 0);
        
    }
    
    /**
     * Ejercicio 1: Verifica si un año ingresado por el usuario es bisiesto.
     * 
     * Un año es bisiesto si:
     * - Es divisible por 4 Y no por 100, O
     * - Es divisible por 400
     * 
     * @param scanner Objeto Scanner para entrada de datos
     */
    public static void ejercicio1(Scanner scanner) {
        System.out.println("\n--- EJERCICIO 1: VERIFICACIÓN DE AÑO BISIESTO ---");
        System.out.print("Ingrese un año: ");
        int año = scanner.nextInt();
        
        if ((año % 4 == 0 && año % 100 != 0) || (año % 400 == 0)) {
            System.out.println("El año " + año + " es bisiesto.");
        } else {
            System.out.println("El año " + año + " no es bisiesto.");
        }
    }
    
    /**
     * Ejercicio 2: Determina el mayor de tres números enteros ingresados.
     * 
     * Utiliza estructuras condicionales anidadas para comparar los tres
     * números y determinar cuál es el mayor.
     * 
     * @param scanner Objeto Scanner para entrada de datos
     */
    public static void ejercicio2(Scanner scanner) {
        System.out.println("\n--- EJERCICIO 2: MAYOR DE TRES NÚMEROS ---");
        System.out.print("Ingrese el primer número: ");
        int num1 = scanner.nextInt();
        System.out.print("Ingrese el segundo número: ");
        int num2 = scanner.nextInt();
        System.out.print("Ingrese el tercer número: ");
        int num3 = scanner.nextInt();
        
        int mayor;
        if (num1 >= num2 && num1 >= num3) {
            mayor = num1;
        } else if (num2 >= num1 && num2 >= num3) {
            mayor = num2;
        } else {
            mayor = num3;
        }
        
        System.out.println("El mayor es: " + mayor);
    }
    
    /**
     * Ejercicio 3: Clasifica a una persona según su edad en diferentes etapas de vida.
     * 
     * Categorías:
     * - Menor de 12 años: "Niño"
     * - Entre 12 y 17 años: "Adolescente" 
     * - Entre 18 y 59 años: "Adulto"
     * - 60 años o más: "Adulto mayor"
     * 
     * @param scanner Objeto Scanner para entrada de datos
     */
    public static void ejercicio3(Scanner scanner) {
        System.out.println("\n--- EJERCICIO 3: CLASIFICACIÓN DE EDAD ---");
        System.out.print("Ingrese su edad: ");
        int edad = scanner.nextInt();
        
        if (edad < 12) {
            System.out.println("Eres un Niño.");
        } else if (edad <= 17) {
            System.out.println("Eres un Adolescente.");
        } else if (edad <= 59) {
            System.out.println("Eres un Adulto.");
        } else {
            System.out.println("Eres un Adulto mayor.");
        }
    }
    
    /**
     * Ejercicio 4: Calcula el precio final de un producto aplicando descuentos
     * según su categoría.
     * 
     * Descuentos por categoría:
     * - Categoría A: 10% de descuento
     * - Categoría B: 15% de descuento  
     * - Categoría C: 20% de descuento
     * 
     * @param scanner Objeto Scanner para entrada de datos
     */
    public static void ejercicio4(Scanner scanner) {
        System.out.println("\n--- EJERCICIO 4: CALCULADORA DE DESCUENTO ---");
        System.out.print("Ingrese el precio del producto: ");
        double precio = scanner.nextDouble();
        System.out.print("Ingrese la categoría del producto (A, B o C): ");
        char categoria = scanner.next().charAt(0);
        
        double descuento = 0;
        switch (Character.toUpperCase(categoria)) {
            case 'A':
                descuento = 0.10;
                break;
            case 'B':
                descuento = 0.15;
                break;
            case 'C':
                descuento = 0.20;
                break;
            default:
                System.out.println("Categoría inválida");
                return;
        }
        
        double precioFinal = precio - (precio * descuento);
        System.out.println("Descuento aplicado: " + (int)(descuento * 100) + "%");
        System.out.println("Precio final: " + precioFinal);
    }
    
    /**
     * Ejercicio 5: Suma únicamente los números pares ingresados por el usuario.
     * 
     * Utiliza un bucle while que continúa solicitando números hasta que
     * el usuario ingrese 0. Solo suma los números pares al total.
     * 
     * @param scanner Objeto Scanner para entrada de datos
     */
    public static void ejercicio5(Scanner scanner) {
        System.out.println("\n--- EJERCICIO 5: SUMA DE NÚMEROS PARES ---");
        int numero = 1;
        int sumaPares = 0;
        
        while (numero != 0) {
            System.out.print("Ingrese un número (0 para terminar): ");
            numero = scanner.nextInt();
            if (numero % 2 == 0 && numero != 0) {
                sumaPares += numero;
            }
        }
        
        System.out.println("La suma de los números pares es: " + sumaPares);
    }
    
    /**
     * Ejercicio 6: Cuenta cuántos números positivos, negativos y ceros
     * ingresa el usuario en exactamente 10 números.
     * 
     * Utiliza un bucle for para solicitar exactamente 10 números
     * y clasifica cada uno en las tres categorías.
     * 
     * @param scanner Objeto Scanner para entrada de datos
     */
    public static void ejercicio6(Scanner scanner) {
        System.out.println("\n--- EJERCICIO 6: CONTADOR DE NÚMEROS ---");
        int positivos = 0, negativos = 0, ceros = 0;
        
        for (int i = 1; i <= 10; i++) {
            System.out.print("Ingrese el número " + i + ": ");
            int numero = scanner.nextInt();
            
            if (numero > 0) {
                positivos++;
            } else if (numero < 0) {
                negativos++;
            } else {
                ceros++;
            }
        }
        
        System.out.println("Resultados:");
        System.out.println("Positivos: " + positivos);
        System.out.println("Negativos: " + negativos);
        System.out.println("Ceros: " + ceros);
    }
    
    /**
     * Ejercicio 7: Valida que el usuario ingrese una nota válida entre 0 y 10.
     * 
     * Utiliza un bucle do-while para garantizar que se solicite la nota
     * al menos una vez, y continúa hasta que se ingrese un valor válido.
     * 
     * @param scanner Objeto Scanner para entrada de datos
     */
    public static void ejercicio7(Scanner scanner) {
        System.out.println("\n--- EJERCICIO 7: VALIDACIÓN DE NOTA ---");
        double nota;
        
        do {
            System.out.print("Ingrese una nota (0-10): ");
            nota = scanner.nextDouble();
            if (nota < 0 || nota > 10) {
                System.out.println("Error: Nota inválida. Ingrese una nota entre 0 y 10.");
            }
        } while (nota < 0 || nota > 10);
        
        System.out.println("Nota guardada correctamente.");
    }
    
    /**
     * Ejercicio 8: Calcula el precio final de un producto aplicando impuestos y descuentos.
     * 
     * Utiliza el método calcularPrecioFinal() para realizar el cálculo
     * con la fórmula: PrecioFinal = PrecioBase + (PrecioBase × Impuesto) - (PrecioBase × Descuento)
     * 
     * @param scanner Objeto Scanner para entrada de datos
     */
    public static void ejercicio8(Scanner scanner) {
        System.out.println("\n--- EJERCICIO 8: CÁLCULO DEL PRECIO FINAL ---");
        System.out.print("Ingrese el precio base del producto: ");
        double precioBase = scanner.nextDouble();
        System.out.print("Ingrese el impuesto en porcentaje (Ejemplo: 10 para 10%): ");
        double impuesto = scanner.nextDouble() / 100;
        System.out.print("Ingrese el descuento en porcentaje (Ejemplo: 5 para 5%): ");
        double descuento = scanner.nextDouble() / 100;
        
        double precioFinal = calcularPrecioFinal(precioBase, impuesto, descuento);
        System.out.println("El precio final del producto es: " + precioFinal);
    }
    
    /**
     * Calcula el precio final de un producto aplicando impuestos y descuentos.
     * 
     * Fórmula utilizada:
     * PrecioFinal = PrecioBase + (PrecioBase × Impuesto) - (PrecioBase × Descuento)
     * 
     * @param precioBase El precio original del producto
     * @param impuesto El porcentaje de impuesto en formato decimal (ej: 0.10 para 10%)
     * @param descuento El porcentaje de descuento en formato decimal (ej: 0.05 para 5%)
     * @return El precio final después de aplicar impuesto y descuento
     */
    public static double calcularPrecioFinal(double precioBase, double impuesto, double descuento) {
        return precioBase + (precioBase * impuesto) - (precioBase * descuento);
    }
    
    /**
     * Ejercicio 9: Calcula el costo de envío y el total de una compra.
     * 
     * Utiliza dos métodos auxiliares:
     * - calcularCostoEnvio() para determinar el costo según peso y zona
     * - calcularTotalCompra() para sumar producto y envío
     * 
     * @param scanner Objeto Scanner para entrada de datos
     */
    public static void ejercicio9(Scanner scanner) {
        System.out.println("\n--- EJERCICIO 9: COSTO DE ENVÍO Y TOTAL ---");
        System.out.print("Ingrese el precio del producto: ");
        double precioProducto = scanner.nextDouble();
        System.out.print("Ingrese el peso del paquete en kg: ");
        double peso = scanner.nextDouble();
        scanner.nextLine(); // Limpiar buffer
        System.out.print("Ingrese la zona de envío (Nacional/Internacional): ");
        String zona = scanner.nextLine();
        
        double costoEnvio = calcularCostoEnvio(peso, zona);
        double totalCompra = calcularTotalCompra(precioProducto, costoEnvio);
        
        System.out.println("El costo de envío es: " + costoEnvio);
        System.out.println("El total a pagar es: " + totalCompra);
    }
    
    /**
     * Calcula el costo de envío basado en el peso del paquete y la zona de destino.
     * 
     * Tarifas:
     * - Nacional: $5 por kilogramo
     * - Internacional: $10 por kilogramo
     * 
     * @param peso El peso del paquete en kilogramos
     * @param zona La zona de envío ("Nacional" o "Internacional")
     * @return El costo total de envío
     */
    public static double calcularCostoEnvio(double peso, String zona) {
        if (zona.equalsIgnoreCase("Nacional")) {
            return peso * 5;
        } else if (zona.equalsIgnoreCase("Internacional")) {
            return peso * 10;
        }
        return 0;
    }
    
    /**
     * Calcula el total de una compra sumando el precio del producto y el costo de envío.
     * 
     * @param precioProducto El precio del producto
     * @param costoEnvio El costo de envío calculado previamente
     * @return El total a pagar (producto + envío)
     */
    public static double calcularTotalCompra(double precioProducto, double costoEnvio) {
        return precioProducto + costoEnvio;
    }
    
    /**
     * Ejercicio 10: Actualiza el stock de un producto después de ventas y recepciones.
     * 
     * Utiliza el método actualizarStock() para calcular el nuevo inventario
     * basado en las operaciones de venta y recepción de mercadería.
     * 
     * @param scanner Objeto Scanner para entrada de datos
     */
    public static void ejercicio10(Scanner scanner) {
        System.out.println("\n--- EJERCICIO 10: ACTUALIZACIÓN DE STOCK ---");
        System.out.print("Ingrese el stock actual del producto: ");
        int stockActual = scanner.nextInt();
        System.out.print("Ingrese la cantidad vendida: ");
        int cantidadVendida = scanner.nextInt();
        System.out.print("Ingrese la cantidad recibida: ");
        int cantidadRecibida = scanner.nextInt();
        
        int nuevoStock = actualizarStock(stockActual, cantidadVendida, cantidadRecibida);
        System.out.println("El nuevo stock del producto es: " + nuevoStock);
    }
    
    /**
     * Actualiza el stock de un producto basado en ventas y recepciones.
     * 
     * Fórmula: NuevoStock = StockActual - CantidadVendida + CantidadRecibida
     * 
     * @param stockActual La cantidad actual en inventario
     * @param cantidadVendida La cantidad vendida que se debe restar del stock
     * @param cantidadRecibida La cantidad recibida que se debe agregar al stock
     * @return El nuevo stock después de las operaciones
     */
    public static int actualizarStock(int stockActual, int cantidadVendida, int cantidadRecibida) {
        return stockActual - cantidadVendida + cantidadRecibida;
    }
    
    /**
     * Ejercicio 11: Aplica un descuento especial usando una variable global.
     * 
     * Utiliza la constante DESCUENTO_ESPECIAL (10%) para calcular
     * el descuento y precio final del producto.
     * 
     * @param scanner Objeto Scanner para entrada de datos
     */
    public static void ejercicio11(Scanner scanner) {
        System.out.println("\n--- EJERCICIO 11: DESCUENTO ESPECIAL ---");
        System.out.print("Ingrese el precio del producto: ");
        double precio = scanner.nextDouble();
        
        calcularDescuentoEspecial(precio);
    }
    
    /**
     * Calcula y muestra el descuento especial aplicado a un producto.
     * 
     * Utiliza la variable global DESCUENTO_ESPECIAL para aplicar un 10%
     * de descuento. Muestra tanto el monto del descuento como el precio final.
     * 
     * @param precio El precio original del producto
     */
    public static void calcularDescuentoEspecial(double precio) {
        double descuentoAplicado = precio * DESCUENTO_ESPECIAL;
        double precioFinal = precio - descuentoAplicado;
        
        System.out.println("El descuento especial aplicado es: " + descuentoAplicado);
        System.out.println("El precio final con descuento es: " + precioFinal);
    }
    
    /**
     * Ejercicio 12: Demuestra el uso básico de arrays con precios de productos.
     * 
     * - Declara e inicializa un array de precios
     * - Muestra los valores originales
     * - Modifica un elemento específico del array
     * - Muestra los valores modificados
     * 
     * Conceptos aplicados: arrays, for-each, modificación por índice
     */
    public static void ejercicio12() {
        System.out.println("\n--- EJERCICIO 12: ARRAY DE PRECIOS ---");
        double[] precios = {199.99, 299.5, 149.75, 399.0, 89.99};
        
        System.out.println("Precios originales:");
        for (double precio : precios) {
            System.out.println("Precio: $" + precio);
        }
        
        // Modificar el precio en el índice 2
        precios[2] = 129.99;
        
        System.out.println("\nPrecios modificados:");
        for (double precio : precios) {
            System.out.println("Precio: $" + precio);
        }
    }
    
    /**
     * Ejercicio 13: Demuestra el uso de recursividad para recorrer arrays.
     * 
     * Similar al ejercicio 12, pero utiliza una función recursiva
     * en lugar de bucles para mostrar el contenido del array.
     * 
     * Conceptos aplicados: arrays, recursividad, modificación por índice
     */
    public static void ejercicio13() {
        System.out.println("\n--- EJERCICIO 13: ARRAY CON RECURSIVIDAD ---");
        double[] precios = {199.99, 299.5, 149.75, 399.0, 89.99};
        
        System.out.println("Precios originales:");
        mostrarPreciosRecursivo(precios, 0);
        
        // Modificar el precio en el índice 2
        precios[2] = 129.99;
        
        System.out.println("\nPrecios modificados:");
        mostrarPreciosRecursivo(precios, 0);
    }
    
    /**
     * Muestra recursivamente los elementos de un array de precios.
     * 
     * Esta función utiliza recursividad en lugar de bucles iterativos
     * para recorrer y mostrar cada elemento del array. La recursión
     * se detiene cuando el índice alcanza la longitud del array.
     * 
     * @param precios Array de precios a mostrar
     * @param indice Índice actual en la recursión (iniciar con 0)
     */
    public static void mostrarPreciosRecursivo(double[] precios, int indice) {
        if (indice < precios.length) {
            System.out.println("Precio: $" + precios[indice]);
            mostrarPreciosRecursivo(precios, indice + 1);
        }
    }
}