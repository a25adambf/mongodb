package com.example.controller;

import java.util.ArrayList;
import java.util.List;

import org.bson.Document;
import org.bson.conversions.Bson;

import com.example.model.Partida;
import com.mongodb.client.model.Accumulators;
import com.mongodb.client.model.Aggregates;

public class ControllerPartida {


    public void insertarPartida(Partida v) {


        try {
            MongoProvider mp = MongoProvider.getInstance();

            Document doc = new Document("xogador", v.getXogador())
            .append("xogo", v.getXogo())
            .append("puntuacion", v.getPuntuacion())
            .append("duracion", v.getDuracion())
            .append("nivel", v.getNivel());

            mp.getCollection("partidas").insertOne(doc);

        } catch (Exception e) {
            System.out.println("Error al insertar partida" + e.getMessage());
        }
    }

    public void puntuacionTotalJugador() {

        List<Bson> listaFiltros = List.of(
            Aggregates.group("$xogador",
                Accumulators.sum("totalPuntos", "$puntuacion")
            )
        ); 

        ArrayList<Document> results = new ArrayList<>();

        try {

            MongoProvider mp = MongoProvider.getInstance();

            mp.getCollection("partidas").aggregate(listaFiltros).into(results);

            System.out.println(results);

        } catch (Exception e) {
            System.out.println("Error al consultar la puntuación total de cada jugador " + e.getMessage());
        }
    }


    public void puntuacionMaximaJugador() {

        List<Bson> listaFiltros = List.of(
            Aggregates.group("$xogador",
                Accumulators.max("Puntuación maxima", "$puntuacion")
            )
        ); 

        ArrayList<Document> results = new ArrayList<>();

        try {

            MongoProvider mp = MongoProvider.getInstance();

            mp.getCollection("partidas").aggregate(listaFiltros).into(results);

            System.out.println(results);

        } catch (Exception e) {
            System.out.println("Error al consultar la puntuación total de cada jugador " + e.getMessage());
        }
    }















    public void cerrarConexion() {

        try {
            MongoProvider mp = MongoProvider.getInstance();

            mp.close();

        } catch (Exception e) {
            System.out.println("Error al cerrar conexción" + e.getMessage());
        }
    }
    
}
