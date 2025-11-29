package com.example.acme.tp12.impl;

import com.example.acme.tp12.api.HelloService;
import com.example.acme.tp12.model.Person;
import jakarta.jws.WebService;

@WebService(serviceName = "HelloService", portName = "HelloServicePort", endpointInterface = "com.example.acme.tp12.api.HelloService", targetNamespace = "http://api.cxf.acme.com/")
public class HelloServiceImpl implements HelloService {

    @Override
    public String sayHello(String name) {
        return "Bonjour, " + (name == null ? "inconnu" : name);
    }

    @Override
    public Person findPersonById(String id) {
        return new Person(id, "Ada Lovelace", 36); // maquette
    }
}