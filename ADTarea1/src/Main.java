//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.

import java.io.File;
import java.io.IOException;

public class Main {
    public static void main(String[] args) {
        //TIP Press <shortcut actionId="ShowIntentionActions"/> with your caret at the highlighted text
        // to see how IntelliJ IDEA suggests fixing it.

        //Ejercicio1
        //System.out.println(eDirectorio("/home/dam/pmdm/ADTarea1/directorioPrueba1","directorioPrueba1"));
        //System.out.println(eDirectorio("directorioPrueba1"));

//Ejericio2
//System.out.println(eFicheiro("/home/dam/pmdm/ADTarea1/ficheiroPrueba.txt","ficheiroPrueba.txt"));

//Ejericico3

        // creaDirectorio("/home/dam/pmdm/ADTarea1/arquivosdir");
        //creaDirectorio("/home/dam/pmdm/ADTarea1/arquivosdir/subdir");

//Ejercicio 4
        //  creaFicheiro("/home/dam/pmdm/ADTarea1/arquivosdir", "Products1.txt");
        // creaFicheiro("/home/dam/pmdm/ADTarea1/arquivosdir/subdir", "Products2.txt");



//Ejercicio 5

        // metodoAcceso("/home/dam/pmdm/ADTarea1/","aasd");
        //  metodoAcceso("/home/dam/pmdm/ADTarea1/arquivosdir","Products1.txt");
//Ejercicio 6

        //  calculaLonxitude("/home/dam/pmdm/ADTarea1/","ficheroPrueba.txt");
        //calculaLonxitude("/home/dam/pmdm/ADTarea1/arquivosdir","Products1.txt");
//Ejercicio 7
        //  mLectura("/home/dam/pmdm/ADTarea1/","aasd");
         //mLectura("/home/dam/pmdm/ADTarea1/arquivosdir","Products1.txt");
//Ejercicio 8
        // mEscritura("/home/dam/pmdm/ADTarea1/","aasd");
        //mEscritura("/home/dam/pmdm/ADTarea1/arquivosdir","Products1.txt");

//Ejercicio 9

        //   borraFicheiro("/home/dam/pmdm/ADTarea1/","aasd");
         // borraFicheiro("/home/dam/pmdm/ADTarea1/arquivosdir","Products1.txt");
          borraFicheiro("/home/dam/pmdm/ADTarea1/arquivosdir/subdir", "Products2.txt");
//Ejercicio 10
        //    borraDirectorio("/home/dam/pmdm/ADTarea1/directorioPrueba1");
           borraDirectorio("/home/dam/pmdm/ADTarea1/arquivosdir/subdir");
           borraDirectorio("/home/dam/pmdm/ADTarea1/arquivosdir");

//Ejercicio 11

        // mContido("/home/dam/pmdm/ADTarea1");


//Ejercicio 12


        //    recurFile("/home/dam/pmdm/ADTarea1/CarpetaPrueba1");
            //recurFile("/home/dam/pmdm/ADTarea1/arquivosdir");

    }


    //ejercicio1
    public static String eDirectorio(String direccion, String cadea) {
        File archivo = new File(direccion);

        if (archivo.getPath().contains(cadea)) {

            return "e directorio";
        } else {
            return "non e directorio";
        }
    }

    //ejercicio2
    public static String eFicheiro(String direccion, String cadea) {
        File archivo = new File(direccion);
        if (archivo.getName().equals(cadea)) {
            return " e focheiro";
        } else {
            return "non e ficheiro";
        }
    }

    //Ejercicio3
    public static void creaDirectorio(String direccion) {

        File directorio = new File(direccion);
        if (!directorio.exists()) {
            directorio.mkdir();
            System.out.println("Done");
        } else {
            if (directorio.isDirectory()) {
                System.out.println("Xa esiste");

            } else {
                System.out.println("Non e diretorio");
            }
        }


    }

    //Ejericio4
    public static void creaFicheiro(String dirName, String fileName) {
        boolean ficheiroSi;
        File directorio = new File(dirName);
        if ((directorio.exists())) {
            directorio = new File(dirName + "/" + fileName);
            try {
                if (!directorio.isFile()) {
                    directorio.createNewFile();
                } else {
                    System.out.println("O documento xa existe");
                }
            } catch (IOException e) {

            }

        } else {
            System.out.println("A direccion non existe");
        }


    }

    //Ejercicio5
    public static void metodoAcceso(String dirName, String fileName) {


        File arquivo = new File(dirName + fileName);

        if (arquivo.canWrite()) {
            System.out.println("escritura si");
        } else {
            System.out.println("escritura non");

        }

        if (arquivo.canRead()) {
            System.out.println("letura si");
        } else {
            System.out.println("letura non");

        }

    }

//Ejercicio6

    public static void calculaLonxitude(String dirName, String fileName) {

        File arquivo = new File(dirName +"/"+ fileName);
        long lonxitudeArquivo = arquivo.length();

        System.out.printf("\n O arquivo pesa: %d Bytes", lonxitudeArquivo);
    }

    //Ejercicio 7
    public static void mLectura(String dirName, String fileName) {

        File arquivo = new File(dirName +"/"+ fileName);

        arquivo.setReadOnly();
    }

//Ejericio 8

    public static void mEscritura(String dirName, String fileName) {

        File arquivo = new File(dirName +"/"+ fileName);


        arquivo.setWritable(true, false);


    }

    //Ejercicio 9

    public static void borraFicheiro(String dirName, String fileName) {
        File arquivo = new File(dirName + "/"+ fileName);

        if (arquivo.isFile() && arquivo.exists()) {
            arquivo.delete();
        } else {
            System.out.println("Nao esiste");
        }

    }

    //Ejericio 10
    public static void borraDirectorio(String dirName) {
        File arquivo = new File(dirName);

        if (arquivo.isDirectory() && arquivo.exists()) {
            arquivo.delete();
        } else {
            System.out.println("Nao esiste");
        }

    }

    //Ejericio 11
    public static void mContido(String dirName) {

        File arquivo = new File(dirName);
        String[] listaArquivos = arquivo.list();
        if (arquivo.isDirectory()) {
            System.out.println();

            for (int i = 0; i < (listaArquivos).length; i++) {

                System.out.println(listaArquivos[i]);
            }

        } else {
            System.out.println("The lcoation is not a directory");
        }

    }
//Ejericio 12

    public static void recurFile(String rutaArquivo) {
        File arquivo = new File(rutaArquivo);
        String[] listaArquivos = arquivo.list();
        File elementoArray;

        for (int i = 0; i < listaArquivos.length; i++) {
            elementoArray = new File(arquivo.getPath() + "/" + listaArquivos[i]);
            System.out.println(listaArquivos[i]);

            if (elementoArray.isDirectory() && elementoArray.list().length > 0) {
                recurFile(elementoArray.getPath());
            }


        }


    }


}







