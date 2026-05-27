wimport java.util.Scanner;

/**
*Calcular cuánto gastaría cada grupo en cada hotel y encontrar cuál es el más barato para ellos
*ENTRADA
*Datos de las habitaciones que necesita cada grupo
*Cantidad de habitaciones dobles y sencillas
*Datos de los precios de las habitaciones en cada hotel
*Precio de habitaciones dobles y sencillas
*SALIDA
*Mostrar la tabla con el gasto total de cada grupo en cada hotel
*Mostrar qué hotel es el más barato para cada grupo
*PROCESO
*Crear una matriz para guardar las habitaciones que necesita cada grupo
*Crear una matriz para guardar los precios de los hoteles
*Crear una matriz para guardar los resultados
*Pedir los datos de las dos matrices

*Hacer la multiplicación de las matrices
*Calcular el gasto de cada grupo en cada hotel
*Guardar los resultados
*Mostrar la matriz con los gastos obtenidos

*Buscar el valor más pequeño de cada grupo
*Identificar el hotel con menor costo
*Mostrar el hotel recomendado para cada grupo
 * @author (your name) 
 * @version (a version number or a date)
 */
public class Grupos
{
    public static void main(String[] args) {
        Scanner leer = new Scanner(System.in);
        
        int[][] hoteles = new int[3][2];  
        int[][] precios = new int[2][3];  
        int[][] producto = new int[3][3]; 
        
        llenarHoteles(hoteles, leer);
        llenarPrecios(precios, leer);
        
        calcularProducto(hoteles, precios, producto);
        
        mostrarProducto(producto);
        
        System.out.print("\nSeleccione un grupo para buscar su hotel mas barato (1, 2 o 3): ");
        int grupoConsulta = leer.nextInt();
        MasBaratoGrupo(producto, grupoConsulta);
        
        System.out.println();
        mostrarOptimosTodosGrupos(producto);
        
        leer.close();
    }
    
    public static void llenarHoteles(int[][] matrizHoteles, Scanner leer) {
        for (int i = 0; i < 3; i++) {
            System.out.println("Grupo " + (i + 1) + ":");
            System.out.print("  Cantidad de habitaciones Dobles: ");
            matrizHoteles[i][0] = leer.nextInt();
            System.out.print("  Cantidad de habitaciones Sencillas: ");
            matrizHoteles[i][1] = leer.nextInt();
        }
    }
    
    public static void llenarPrecios(int[][] matrizPrecios, Scanner leer) {
        for (int j = 0; j < 3; j++) {
            System.out.println("Hotel " + (j + 1) + ":");
            System.out.print("  Precio habitacion Doble: ");
            matrizPrecios[0][j] = leer.nextInt();
            System.out.print("  Precio habitacion Sencilla: ");
            matrizPrecios[1][j] = leer.nextInt();
        }
    }
    
    public static void calcularProducto(int[][] matrizHoteles, int[][] matrizPrecios, int[][] matrizProducto) {
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                matrizProducto[i][j] = (matrizHoteles[i][0] * matrizPrecios[0][j]) + (matrizHoteles[i][1] * matrizPrecios[1][j]);
            }
        }
    }
    
    public static void mostrarProducto(int[][] matrizProducto) {
        System.out.println("\nMatriz de Costos Resultante (Grupos x Hoteles):");
        System.out.println("    \tH1\tH2\tH3");
        for (int i = 0; i < 3; i++) {
            System.out.print("G" + (i + 1) + "\t");
            for (int j = 0; j < 3; j++) {
                System.out.print(matrizProducto[i][j] + "\t");
            }
            System.out.println();
        }
    }
    
    public static void MasBaratoGrupo(int[][] matrizProducto, int grupo) {
        if (grupo < 1 || grupo > 3) {
            System.out.println("Grupo no valido.");
            return;
        }
        int fila = grupo - 1;
        int min = matrizProducto[fila][0];
        int hotelMin = 1;
        
        for (int j = 1; j < 3; j++) {
            if (matrizProducto[fila][j] < min) {
                min = matrizProducto[fila][j];
                hotelMin = j + 1;
            }
        }
        System.out.println("Para el Grupo " + grupo + " el hotel mas barato es el Hotel " + hotelMin + " con un costo de $" + min);
    }
    
    public static void mostrarOptimosTodosGrupos(int[][] matrizProducto) {
        for (int i = 0; i < 3; i++) {
            int min = matrizProducto[i][0];
            int hotelMin = 1;
            for (int j = 1; j < 3; j++) {
                if (matrizProducto[i][j] < min) {
                    min = matrizProducto[i][j];
                    hotelMin = j + 1;
                }
            }
            System.out.println("El grupo " + (i + 1) + " deberia hospedarse en el hotel " + hotelMin);
        }
    }
}
