package parcial3;
import java.io.IOException;
import java.util.Scanner;
import java.io.BufferedWriter;
import java.io.FileWriter;

class Sala{
public static final int Filas = 5;
public static final int Columnas = 5;

private String [][] asientos = new String [Filas][Columnas];

    public Sala(){
        for (int i=0; i<Filas; i++){
            for(int h=0; h<Columnas; h++){ //tomé la decisión de nombrar las columnas cono H ya que no tengo la letra j
                asientos[i][h] = "D";
            }
        }
    }

    public void mostrar(){
        System.out.println();
        System.out.println("=========PANTALLA========");
        System.out.println();
        System.out.print("  ");
        for (int h=0; h<Columnas; h++){
            System.out.print("  C"+(h+1)+"");
        }
        System.out.println();
        for(int i=0; i< Filas; i++){
            System.out.print("F"+ (i+1)+"  ");
            for (int h=0; h<Columnas; h++){
                System.out.print(asientos[i][h]+ "   ");
            }
            System.out.println();
        }
        System.out.println();
        System.out.println("D = Disponible  0 = Ocupado");
        System.out.println("Asientos Disponibles: " + contarDisponibles());
    }
    
    public boolean estaDisponible (int fila, int columna){
        return asientos [fila - 1][columna - 1] .equals("D");
    }
    
    public void ocupar(int fila, int columna){
        asientos[fila-1][columna-1] = "O";
    }
    
    public int contarOcupados(){
        int contador =0;
        for (int i=0; i< Filas; i++){
            for(int h=0; h<Columnas; h++){
                if (asientos[i][h].equals("O")){
                    contador++;
                }
            }        
        }
        return contador;
    }
    
    public int contarDisponibles(){
        return (Filas*Columnas)- contarOcupados();
    }
    
    public boolean estaLlena(){
        return contarOcupados()== Filas*Columnas;
    }
    
    public String listarVendidos() {
        String lista = "";
        for (int i = 0; i < Filas; i++) {
            for (int j = 0; j < Columnas; j++) {
                if (asientos[i][j].equals("O")) {
                    if (!lista.equals("")) {
                        lista = lista + ", ";
                    }
                    lista = lista + "F" + (i + 1) + "-C" + (j + 1);
                }
            }
        }
        if (lista.equals("")) {
            lista = "Ninguno";
        }
        return lista;
    }
}

class Pelicula{
    
    private String titulo;
    private int duracion;
    private String clasificacion;
    private Sala sala;
    
    public Pelicula(String titulo, int duracion, String clasificacion){
        this.titulo = titulo;
        this.duracion = duracion;
        this.clasificacion = clasificacion;
        this.sala = new Sala();
    }
    
    public String getTitulo(){
        return titulo;
    }
    
    public int getDuracion(){
        return duracion;
    }
    
    public String getClasificacion(){
        return clasificacion;
    }
    
    public Sala getSala(){
        return sala;
    }
}

public class Parcial3 {
    static final int Precio_Entrada = 12000;
    static final int Maximo_Peliculas = 10;
    static final int Minimo_Peliculas = 3;
    
    static Pelicula[] cartelera = new Pelicula[Maximo_Peliculas];
    static int totalPeliculas = 0;
    
    static Scanner teclado = new Scanner(System.in);
    
public static void main(String[] args) {
    
    int opcion = 0;
    System.out.println("===============================");
    System.out.println("    Bienvenido a CineUNIAXC    "); //recordemos que no tengo dicha letra
    System.out.println("===============================");
    
    while (opcion !=7){
        mostrarMenu();
        opcion = leerEntero("Elixa una opción: ");
        
        if (opcion==1){
            registrarPelicula();
        }else if (opcion==2){
            verCartelera();
        }else if (opcion==3){
            comprarEntrada();
        }else if (opcion==4){
            verEstadoSala();
        }else if (opcion==5){
            consultarIngresos();
        }else if (opcion==6){
            generarTXT();
        }else if (opcion==7){
            System.out.println("Gracias por usar CineUNIAXC. Hasta pronto!");
        }else {
            System.out.println("Opción Inválida. Elixa un número del 1 al 7.");
        }                     
    }
    teclado.close();
}

    static void mostrarMenu() {
        System.out.println();
        System.out.println("=== Menú Principal ===");
        System.out.println("1. Registrar pelicula");
        System.out.println("2. Ver cartelera");
        System.out.println("3. Comprar entrada");
        System.out.println("4. Ver estado de la sala");
        System.out.println("5. Consultar ingresos");
        System.out.println("6. Generar respaldo TXT");
        System.out.println("7. Salir");
        System.out.println("======================");
}
    
    static void registrarPelicula() {
        if (totalPeliculas == Maximo_Peliculas){
            System.out.println("La Cartelera está llena (maximo "
                    + Maximo_Peliculas + " peliculas).");
        } else {
            System.out.println();
            System.out.println("=== Registrar Película ===");
            String titulo = leerTexto("Titulo: ");
            int duracion = leerEnteroEnRango("Duracion en minutos (1-500): ", 1, 500);
            String clasificacion = leerTexto("Clasificación (ej. Todo Público, +12, +15, +18): ");
            cartelera[totalPeliculas] = new Pelicula(titulo, duracion, clasificacion);
            totalPeliculas++;
            System.out.println("Película Registrada Correctamente.");
            
            if (totalPeliculas<Minimo_Peliculas){
                int faltan = Minimo_Peliculas - totalPeliculas;
                System.out.println("Faltan " + faltan + " pelicula(s) para completar el minimo de " + Minimo_Peliculas + ".");
            } else {
                System.out.println("La Cartelera ya cumple el mínimo de " + Minimo_Peliculas + " peliculas.");
            }
        }
    }
    static void verCartelera() {
        System.out.println();
        System.out.println("=== Cartelera ===");
        if (totalPeliculas == 0){
            System.out.println("No hay Peliculas registradas.");
        } else {
            for (int i =0; i < totalPeliculas; i++){
                System.out.println((i+1) + ". " + cartelera[i].getTitulo() + " | " + cartelera[i].getDuracion() + " min" + " | " + cartelera[i].getClasificacion());
            }
        }
    }
    
    static int seleccionarPelicula(){
        if (totalPeliculas < Minimo_Peliculas){
            System.out.println("Debe registrar al menos " + Minimo_Peliculas + " peliculas (hay " + totalPeliculas + ").");
            return -1;
        }
        verCartelera();
        int numero = leerEntero("Seleccione el número de la película: ");
        if (numero < 1 || numero > totalPeliculas){
            System.out.println("Película NO Válida.");
            return -1;
        }
        return numero - 1;
    }
    
    static void comprarEntrada() {
        int posicion = seleccionarPelicula();
        if (posicion == -1) {
            return;
        }

        Pelicula pelicula = cartelera[posicion];
        Sala sala = pelicula.getSala();
        int otra = 1;   // 1 = seguir comprando, 2 = terminar

        System.out.println();
        System.out.println("--- COMPRAR ENTRADA: " + pelicula.getTitulo() + " ---");

        while (otra == 1) {
            if (sala.estaLlena()) {
                System.out.println("La sala esta llena. No hay asientos disponibles para esta pelicula.");
                otra = 2;
            } else {
                sala.mostrar();

                int fila = leerEnteroEnRango("Fila (1-5): ", 1, Sala.Filas);
                int columna = leerEnteroEnRango("Columna (1-5): ", 1, Sala.Columnas);

                if (sala.estaDisponible(fila, columna)) {
                    sala.ocupar(fila, columna);
                    System.out.println();
                    System.out.println("Venta exitosa!");
                    System.out.println("Pelicula: " + pelicula.getTitulo());
                    System.out.println("Asiento: Fila " + fila + ", Columna " + columna);
                    System.out.println("Valor de la entrada: " + formatearPesos(Precio_Entrada));
                } else {
                    System.out.println("El asiento F" + fila + "-C" + columna
                            + " ya esta ocupado. Elija otro asiento.");
                }

                otra = leerEnteroEnRango("Desea comprar otra entrada para esta pelicula? (1 = Si, 2 = No): ", 1, 2);
            }
        }
    }
    
    static void verEstadoSala() {
        int posicion = seleccionarPelicula();
        if (posicion == -1){
            return;
        }
        System.out.println();
        System.out.println("=== Sala: " + cartelera[posicion].getTitulo() + " ===");
        cartelera[posicion].getSala().mostrar();
    }

    static void consultarIngresos() {
        System.out.println();
        System.out.println("=== Ingresos del Cine ===");
        
        if (totalPeliculas == 0){
            System.out.println("No hay peliculas registradas.");
            System.out.println("Entradas Vendidas: 0");
            System.out.println("Ingresos totales:" + formatearPesos(0));
        } else {
            int totalEntradas = 0;
            for (int i=0; i<totalPeliculas; i++){
                int vendidas = cartelera[i].getSala().contarOcupados();
                totalEntradas = totalEntradas + vendidas;
                System.out.println(cartelera[i].getTitulo() + ": " + vendidas + " entrada(s) - " + formatearPesos(vendidas * Precio_Entrada));
            }
            System.out.println("==============================");
            System.out.println("Total Entradas Vendidas: " + totalEntradas);
            System.out.println("Ingresos Totales: " + formatearPesos(totalEntradas*Precio_Entrada));
        }
    }
    
    static void escribirLinea(BufferedWriter archivo, String texto) throws IOException {
        archivo.write(texto);
        archivo.newLine();
    }
    
    static void generarTXT() {
        if (totalPeliculas == 0){
            System.out.println("NO hay peliculas registradas. No hay nada que guardar");
            return;
        }
        
        String ruta = "/home/mnauxb/Escritorio/ventas_cineuniajc.txt";
        
        try {
            FileWriter fw = new FileWriter(ruta);
            BufferedWriter bw = new BufferedWriter(fw);
            
            escribirLinea(bw, "======================================" );            
            escribirLinea(bw, "=== CineUniaxc - Reporte de Ventas ===" );        
            escribirLinea(bw, "======================================" );
            
            int totalEntradas = 0;
            for (int i=0; i < totalPeliculas; i++){
                Sala sala = cartelera[i].getSala();
                int vendidas = sala.contarOcupados();
                totalEntradas = totalEntradas + vendidas;
                
                escribirLinea(bw, "");
                escribirLinea(bw, "Pelicula: " + cartelera[i].getTitulo());
                escribirLinea(bw, "Asientos Vendidos : " + sala.listarVendidos());
                escribirLinea(bw, "Entradas vendidas: " + vendidas);
                escribirLinea(bw, "Ingresos: " + formatearPesos(vendidas*Precio_Entrada));
            }
            
            escribirLinea(bw, "");
            escribirLinea(bw, "======================================");
            escribirLinea(bw, "Total Entradas Vendidas: " + totalEntradas);
            escribirLinea(bw, "Total Ingresos: " + formatearPesos(totalEntradas*Precio_Entrada));

            bw.close();
            
            System.out.println("Archivo generado correctamente en: " + ruta);
            } catch (IOException e) {
                System.out.println("Error al generar el archivo TXT en: " + ruta);
        }
    }
    static String leerTexto(String mensaxe) {
        String texto = "";
        while (texto.equals("")){
            System.out.println(mensaxe);
            texto = teclado.nextLine().trim();
            if (texto.equals("")){
                System.out.println("Este dato es obligatario. Intente de nuevo");
            }
        }
        return texto;
    }  
    
    static int leerEntero(String mensaxe){
        int numero = 0;
        boolean valido = false;
        while (!valido){
            System.out.println(mensaxe);
            String texto = teclado.nextLine().trim();
            try{
                numero = Integer.parseInt(texto);
                valido = true;
            } catch (NumberFormatException e){
                System.out.println("Dato Inválido. Escriba solo números.");
            }
        }
        return numero;
    }
    
    static int leerEnteroEnRango(String mensaxe, int minimo, int maximo){
        int numero = leerEntero(mensaxe);
        while (numero < minimo || numero > maximo){
            System.out.println("Valor Fuera de Rango. Debe estra entre " + minimo + "y" + maximo + ".");
        numero = leerEntero(mensaxe);
        }
        return numero;
    }

    static String formatearPesos(int valor) {
        String texto = String.valueOf(valor);
        String resultado = "";
        int contador = 0;
        for (int i = texto.length() - 1; i>= 0; i--){
            if (contador == 3){
                resultado = "." + resultado;
                contador = 0;
            }
            resultado = texto.charAt(i) + resultado;
            contador++;
        }
        return "$" + resultado;
    }
    
}
