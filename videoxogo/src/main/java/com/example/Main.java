package com.example;

import com.example.controller.ControllerPartida;
import com.example.model.Partida;

public class Main {
    
    public static void main(String[] args) {

       // Partida partida1 = new Partida("Mario","Space Invaders",1200,15,3);
        //Partida partida2 = new Partida("Mario","Space Invaders",1400,15,3);
       // Partida partida3 = new Partida("Tomás","Space Invaders",1200,15,3);

        ControllerPartida cp = new ControllerPartida();

        //cp.insertarPartida(partida1);
        //cp.insertarPartida(partida2);
        //cp.insertarPartida(partida3);

        cp.puntuacionTotalJugador();

        cp.cerrarConexion();

    }
}