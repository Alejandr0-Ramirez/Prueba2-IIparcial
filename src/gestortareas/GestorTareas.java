package gestortareas;

import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.util.Scanner;

public class GestorTareas{
    private static final String ARCHIVO="tareas.txt";

    public static void main(String[] args){
        Scanner lea=new Scanner(System.in);
        int opcion=0;

        do{
            System.out.println("GESTOR DE TAREAS");
            System.out.println("====================");
            System.out.println("1. Agregar tarea");
            System.out.println("2. Mostrar tareas");
            System.out.println("3. Completar tarea");
            System.out.println("4. Salir");
            System.out.print("Selecciona una opcion: ");
            
            try{
                opcion=Integer.parseInt(lea.nextLine());
            }catch(NumberFormatException e){
                opcion=0;
            }

            switch(opcion){
                case 1:
                    System.out.print("Ingresa la nueva tarea: ");
                    String nuevaTarea=lea.nextLine();
                    agregarTarea(nuevaTarea);
                    break;
                case 2:
                    mostrarTareas();
                    break;
                case 3:
                    System.out.print("Numero de tarea a completar: ");
                    try{
                        int numTarea=Integer.parseInt(lea.nextLine());
                        completarTarea(numTarea);
                    }catch(NumberFormatException e){
                        System.out.println("Numero no valido.");
                    }
                    break;
                case 4:
                    System.out.println("Hasta luego!");
                    break;
                default:
                    System.out.println("Opcion invalida. Intenta de nuevo.\n");
            }
        }while(opcion!=4);

        lea.close();
    }

    private static void agregarTarea(String tarea){
        try(FileWriter fw=new FileWriter(new File(ARCHIVO), StandardCharsets.UTF_8, true)){
            fw.write("[ ] "+tarea+"\n");
            System.out.println("\n✓ Tarea agregada: "+tarea+"\n");
        }catch(IOException e){
            System.out.println("Error al escribir en el archivo.");
        }
    }

    private static void mostrarTareas(){
        System.out.println("\nLISTA DE TAREAS");
        System.out.println("====================");

        File f=new File(ARCHIVO);
        if(!f.exists()||f.length()==0){
            System.out.println("No hay tareas registradas\n");
            return;
        }

        try(FileReader fr=new FileReader(f, StandardCharsets.UTF_8)){
            int i;
            int contadorLineas=1;
            StringBuilder lineaActual=new StringBuilder();

            while((i=fr.read())!=-1){
                char c=(char)i;

                if(c=='\n'){
                    if(lineaActual.length()>0){
                        System.out.println(contadorLineas+". "+lineaActual);
                        contadorLineas++;
                        lineaActual=new StringBuilder();
                    }
                }else{
                    lineaActual.append(c);
                }
            }

            if(lineaActual.length()>0){
                System.out.println(contadorLineas+". "+lineaActual);
            }

            System.out.println();
        }catch(IOException e){
            System.out.println("Error al leer el archivo.");
        }
    }

    private static void completarTarea(int numeroTarea){
        File f=new File(ARCHIVO);
        if(!f.exists()){
            System.out.println("No hay tareas para completar.\n");
            return;
        }

        String contenidoCompleto="";
        try(FileReader fr=new FileReader(f, StandardCharsets.UTF_8)){
            int i;
            while((i=fr.read())!=-1){
                contenidoCompleto+=(char)i;
            }
        }catch(IOException e){
            System.out.println("Error al leer el archivo.");
            return;
        }

        String[] lineas=contenidoCompleto.split("\n");

        if(numeroTarea<1||numeroTarea>lineas.length){
            System.out.println("Numero de tarea invalido.\n");
            return;
        }

        String tareaModificada="";
        String lineaDestino=lineas[numeroTarea-1];

        if(lineaDestino.trim().isEmpty()){
            System.out.println("Numero de tarea invalido.\n");
            return;
        }

        if(lineaDestino.startsWith("[ ]")){
            lineas[numeroTarea-1]="[✓]"+lineaDestino.substring(3);
            tareaModificada=lineaDestino.substring(4);
        }else{
            System.out.println("La tarea ya estaba completada.\n");
            return;
        }

        try(FileWriter fw=new FileWriter(new File(ARCHIVO), StandardCharsets.UTF_8, false)){
            for(String linea:lineas){
                if(!linea.trim().isEmpty()){
                    fw.write(linea+"\n");
                }
            }
            System.out.println("\n✓ Tarea #"+numeroTarea+" completada: "+tareaModificada+"\n");
        }catch(IOException e){
            System.out.println("Error al actualizar el archivo.");
        }
    }
}