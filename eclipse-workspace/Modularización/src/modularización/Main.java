package modularización;

import java.util.Scanner; //PERMITE LEER DATOS INGRESADOS POR EL USUARIO 
import java.util.Random; //PERMITE GENERAR NUMEROS ALEATORIOS 

//CLASE PRINCIPAL DEL PROGRAMA 
public class Main {
	static Scanner sc = new Scanner(System.in);
	
	public static void main(String[] args) {
	
		        int opcion; //VARIABLE PARA GUARDAR LA OPCION DE MENÚ
		        
		        // CICLO QUE SE MANTIENE HASTA QUE EL USUARIO ELIJA SALIR 
		        do {
		            mostrarMenu();
		            opcion = leerEntero("Elija una opción: ");
		            
		         // ESTRUCTURA PARA EJECUTAR LA OPCION ELEGIDA 
		            switch (opcion) {
		                case 1 -> calculadora();
		                case 2 -> validarContrasena();
		                case 3 -> numerosPrimos();
		                case 4 -> sumaPares();
		                case 5 -> conversionTemperatura();
		                case 6 -> contadorVocales();
		                case 7 -> factorial();
		                case 8 -> juegoAdivinanza();
		                case 9 -> pasoPorReferencia();
		                case 10 -> tablaMultiplicar();
		                case 0 -> System.out.println("Salir del programa...");
		                default -> System.out.println("Opción inválida.");
		            }

		            System.out.println();

		        } while (opcion != 0);// SE REPITE HASTA QUE LA OPCION SEA 0
		    }

		    //MENÚ PRINCIPAL
		    static void mostrarMenu() {
		        System.out.println("MENÚ PRINCIPAL");
		        System.out.println("1. Calculadora básica");
		        System.out.println("2. Validación de contraseña");
		        System.out.println("3. Números primos");
		        System.out.println("4. Suma de números pares");
		        System.out.println("5. Conversión de temperatura");
		        System.out.println("6. Contador de vocales");
		        System.out.println("7. Cálculo de factorial");
		        System.out.println("8. Juego de adivinanza");
		        System.out.println("9. Paso por referencia");
		        System.out.println("10. Tabla de multiplicar");
		        System.out.println("0. Salir");
		    }

		    // LEE UN NUMERO ENTERO VALIDANDO ERRORES 
		    static int leerEntero(String mensaje) {
		        int num;
		        while (true) {
		            try {
		                System.out.print(mensaje);
		                num = Integer.parseInt(sc.nextLine());
		                return num;
		            } catch (Exception e) {
		                System.out.println("Error: Ingrese un número válido.");
		            }
		        }
		    }
		    
		    //LEE UN NUMERO DECIMAL ACEPTANDO ERRORES
		    static double leerDouble(String mensaje) {
		        double num;
		        while (true) {
		            try {
		                System.out.print(mensaje);
		                num = Double.parseDouble(sc.nextLine());
		                return num;
		            } catch (Exception e) {
		                System.out.println("Error: Ingrese un número válido.");
		            }
		        }
		    }

		                                      // CALCULADORA
		    
		    // METODO PRINCIPAL PARA LAS OPERACIONES 
		    static void calculadora() {
		    	
		    	//PIDE INGRESAR LOS NUMEROS AL USUARIO
		        double a = leerDouble("Ingrese el primer número: ");
		        double b = leerDouble("Ingrese el segundo número: ");
		        
		        //MENU DE OPERACIONES  
		        System.out.println("1. Suma");
		        System.out.println("2. Resta");
		        System.out.println("3. Multiplicación");
		        System.out.println("4. División");

		        int op = leerEntero("Seleccione operación: ");
		        
		        //SE EJECUTA LA OPCION ELEGIDA
		        switch (op) {
		            case 1 -> System.out.println("Resultado: " + sumar(a, b));
		            case 2 -> System.out.println("Resultado: " + restar(a, b));
		            case 3 -> System.out.println("Resultado: " + multiplicar(a, b));
		            case 4 -> {
		                if (b != 0)
		                    System.out.println("Resultado: " + dividir(a, b));
		                else
		                    System.out.println("No se puede dividir entre cero.");
		            }
		            default -> System.out.println("Opción inválida.");
		        }
		    }
             //METODOS MATEMATICOS 
		    static double sumar(double a, double b) { return a + b; }
		    static double restar(double a, double b) { return a - b; }
		    static double multiplicar(double a, double b) { return a * b; }
		    static double dividir(double a, double b) { return a / b; }

		    // CONTRASEÑA
		    
		    //VALIDA LA CONTRASEÑA USANDO DO-WHILE 
		    static void validarContrasena() {
		        String clave;
		        do {
		            System.out.print("Ingrese contraseña: ");
		            clave = sc.nextLine();
		        } while (!clave.equals("1234"));

		        System.out.println("Acceso concedido.");
		    }
		    

		    // PRIMOS
		    
		    //PIDE UN NUMERO AL USUARIO Y VERIFICA SI ES PRIMO
		    static void numerosPrimos() {
		        int n = leerEntero("Ingrese el número: ");
		        System.out.println(esPrimo(n) ? "Es primo" : "No es primo");
		    }
            
		    //FUNCION QUE DETERMINA SI UN NUMERO ES PRIMO
		    static boolean esPrimo(int n) {
		        if (n <= 1) return false;
		        for (int i = 2; i <= Math.sqrt(n); i++)
		            if (n % i == 0) return false;
		        return true;
		    }

		    //SUMA DE NUMEROS PARES
		    
		    //SUMA NUMEROS PARES HASTA QUE EL USUARIO INGRESE 0
		    static void sumaPares() {
		        int suma = 0, n;
		        while (true) {
		            n = leerEntero("Ingrese el número (0 para salir): ");
		            if (n == 0) break;
		            if (n % 2 == 0) suma += n;
		        }
		        System.out.println("Suma de pares: " + suma);
		    }

		    // CONVERSION DE TEMPERATURA
		    static void conversionTemperatura() {
		        System.out.println("1. Celsius a Fahrenheit");
		        System.out.println("2. Fahrenheit a Celsius");
		        int op = leerEntero("Seleccione: ");

		        if (op == 1) {
		            double c = leerDouble("Ingrese Celsius: ");
		            System.out.println("Resultado: " + celsiusAFahrenheit(c));
		        } else if (op == 2) {
		            double f = leerDouble("Ingrese Fahrenheit: ");
		            System.out.println("Resultado: " + fahrenheitACelsius(f));
		        }
		    }

		    static double celsiusAFahrenheit(double c) { return (c * 9 / 5) + 32; }
		    static double fahrenheitACelsius(double f) { return (f - 32) * 5 / 9; }

		    // CONTADOR DE VOCALES 
		    
		    //CUENTA LAS VOCALES EN UNA CADENA 
		    static void contadorVocales() {
		        System.out.print("Ingrese texto: ");
		        String texto = sc.nextLine();
		        System.out.println("Cantidad de vocales: " + contarVocales(texto));
		    }

		    static int contarVocales(String texto) {
		        int cont = 0;
		        texto = texto.toLowerCase();
		        for (char c : texto.toCharArray()) {
		            if ("aeiou".indexOf(c) != -1) cont++;
		        }
		        return cont;
		    }

		    // FACTORIAL
		    static void factorial() {
		        int n;
		        do {
		            n = leerEntero("Ingrese número no negativo: ");
		        } while (n < 0);

		        System.out.println("Factorial: " + calcularFactorial(n));
		    }

		    static long calcularFactorial(int n) {
		        long f = 1;
		        for (int i = 1; i <= n; i++) f *= i;
		        return f;
		    }

		    //JUEGO DE ADIVINANZA
		    static void juegoAdivinanza() {
		        Random r = new Random();
		        int secreto = r.nextInt(100) + 1;
		        int intento;

		        do {
		            intento = leerEntero("Adivina el número (1-100): ");
		            if (intento < secreto) System.out.println("Más alto");
		            else if (intento > secreto) System.out.println("Más bajo");
		        } while (intento != secreto);

		        System.out.println("¡Correcto!");
		    }

		    // PASO POR REFERENCIA
		    static void pasoPorReferencia() {
		        int[] nums = {40, 80};
		        System.out.println("Antes: " + nums[0] + " - " + nums[1]);
		        intercambiar(nums);
		        System.out.println("Después: " + nums[0] + " - " + nums[1]);
		    }

		    static void intercambiar(int[] v) {
		        int temp = v[0];
		        v[0] = v[1];
		        v[1] = temp;
		    }

		    // TABLA DE MULTIPLICAR 
		    static void tablaMultiplicar() {
		        int n = leerEntero("Ingrese número: ");
		        for (int i = 1; i <= 10; i++) {
		            System.out.println(n + " x " + i + " = " + (n * i));
		        }
		    }
		
	}
	
		           