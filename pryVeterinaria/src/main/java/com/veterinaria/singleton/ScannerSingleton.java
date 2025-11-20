package com.veterinaria.singleton;

import java.util.Scanner;

public class ScannerSingleton {
    private static ScannerSingleton instancia;
    private final Scanner scanner;

    private ScannerSingleton() {
        this.scanner = new Scanner(System.in);
    }

    public static ScannerSingleton getInstancia() {
        if (instancia == null) {
            instancia = new ScannerSingleton();
        }
        return instancia;
    }

    public Scanner getScanner() {
        return scanner;
    }

    public void cerrar() {
        if (scanner != null) {
            scanner.close();
        }
    }
}


