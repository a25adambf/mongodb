package com.example;

import org.bson.Document;

import com.mongodb.client.model.Filters;

public class Main {
    public static void main(String[] args) {

        //nombre edad ciclo

        try (MongoProvider mp = new MongoProvider()) {


            Document document = new Document("nombre", "oscar").append("edad", 22).append("ciclo", "dam");
            mp.alumnado().insertOne(document);

            

            for (Document doc : mp.alumnado().find(Filters.eq("edad",22))) {
                System.out.println(doc);   
            }


            mp.alumnado().deleteOne(Filters.eq("ciclo","dam"));

            
        } catch (Exception e) {
        }
    }
}