package com.veterinaria.observer;

import java.util.ArrayList;
import java.util.List;

public class GestorNotificaciones implements Subject {
    private static GestorNotificaciones instancia;
    private final List<Observer> observers;

    private GestorNotificaciones() {
        this.observers = new ArrayList<>();
    }

    public static GestorNotificaciones getInstancia() {
        if (instancia == null) {
            instancia = new GestorNotificaciones();
        }
        return instancia;
    }

    @Override
    public void agregarObserver(Observer observer) {
        if (!observers.contains(observer)) {
            observers.add(observer);
        }
    }

    @Override
    public void eliminarObserver(Observer observer) {
        observers.remove(observer);
    }

    @Override
    public void notificarObservers(String evento, Object datos) {
        for (Observer observer : observers) {
            observer.actualizar(evento, datos);
        }
    }
}


