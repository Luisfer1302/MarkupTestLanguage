package org.example;

import com.fasterxml.jackson.databind.ObjectMapper;

public class Main {
    public static void main(String[] args) throws Exception{

        ObjectMapper mapper = new ObjectMapper();
        Persona persona = new Persona("Luis", 27);
        //Convertir objeto a JSON
        String json = mapper.writeValueAsString(persona);
        System.out.println("Objeto a JSON:");
        System.out.println(json);

        //Convetir JSON a objeto
        Persona personaJson = mapper.readValue(json, Persona.class);
        System.out.println("JSON a objeto:");
        System.out.println(personaJson.getNombre() + " - " + personaJson.getEdad());

    }
}