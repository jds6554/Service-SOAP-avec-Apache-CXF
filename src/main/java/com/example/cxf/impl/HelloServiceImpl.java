package com.example.cxf.impl;

import com.example.cxf.api.HelloService;
import com.example.cxf.model.Person;
import jakarta.jws.WebService;

@WebService(
    serviceName = "HelloService",
    portName = "HelloServicePort",
    endpointInterface = "com.example.cxf.api.HelloService",
    targetNamespace = "http://api.cxf.example.com/"
)
public class HelloServiceImpl implements HelloService {

    @Override
    public String sayHello(String name) {
        return "Bonjour, " + (name == null ? "inconnu" : name) + " !";
    }

    @Override
    public Person findPersonById(int id) {
        return new Person(id, "Alice", 28);
    }
}
