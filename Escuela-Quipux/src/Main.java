import java.util.*;
import java.util.ArrayList;
import java.util.Scanner;
public class Main {
    public static void main(String[] args) {


        Materia codigo = new Materia();
        codigo.setCodigo(1713); // Codigo de profesor

        Scanner sc = new Scanner(System.in);
        System.out.println("Ingrese su nombre: ");

        String nombre = sc.nextLine();

        boolean continuar = true;
        while(continuar) {

            System.out.println("Hola " + nombre + " quieres ingresar como? \n1. Profesor\n2. Estudiante \n3. Material de estudio \n4. Salir");
            int opc = sc.nextInt();

            switch (opc) {
                case 1:

                    System.out.println("Hola " + nombre + " digita el codigo de profesor"); // Codigo de profesor "1713"

                    int codigoVerif = sc.nextInt();

                    boolean conti = true;
                    while (conti) {
                        if (codigoVerif == codigo.getCodigo()) {


                            System.out.println("Bienvenido profesor " + nombre + " que desea hacer? \n1. Enseñar\n2. Evaluar \n3. Salir");


                            int op = sc.nextInt();


                            switch (op) {
                                case 1:

                                    Profesor.enseñar();
                                    break;
                                case 2:
                                    Profesor.evaluar();

                                    int respue = sc.nextInt();
                                    if (respue == 3) {
                                        System.out.println("El estudiante ha respondido correctamente");
                                    } else {
                                        System.out.println("El estudiante ha respondido incorrectamente");
                                    }
                                    break;

                                case 3:
                                    conti = false;
                                    System.out.println("Saliendo");
                                    break;
                                default:
                                    System.out.println("Opción no válida");
                                    break;
                            }


                    } else{
                    System.out.println("Codigo de profesor incorrecto");
                    return;
                }
            }
                    break;

                case 2:

                    boolean seguir = true;
                    while (seguir) {

                    System.out.println("Hola " + nombre + " que desea hacer? \n1. Estudiar\n2. Hacer tarea \n3. Salir");
                    int opcion = sc.nextInt();
                    switch (opcion) {

                        case 1:
                            Estudiante.estudiar();

                            break;
                        case 2:

                            Estudiante.hacerTarea();
                            int resp = sc.nextInt();

                            if (resp == 3) {
                                System.out.println("Respuesta correcta");
                            } else {
                                System.out.println("Respuesta incorrecta");
                            }
                            break;
                            case 3:
                                seguir = false;
                                System.out.println("Saliendo");
                                break;
                        default:
                            System.out.println("Opción no válida");
                            break;
                    }
                    }

                    break;

                case 3:

                    System.out.println("Hola " + nombre + " aqui tienes material de estudio para practicar: \nhttps://www.hackerrank.com/ (Problemas de programacion para desarrollar tu logica \n https://www.icfes.gov.co (Cuadernillos para estudio autodidacta \nhttps://www.bbc.co.uk/learningenglish (Mejorar tu ingles)");
                    break;

                case 4:
                    continuar = false;
                    System.out.println("Saliendo");
                    break;
                default:
                    System.out.println("Opción no válida");
                    break;

            }
        }
    }
}