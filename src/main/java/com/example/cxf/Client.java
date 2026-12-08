package com.example.cxf;

import com.example.cxf.api.HelloService;
import com.example.cxf.model.Person;
import org.apache.cxf.jaxws.JaxWsProxyFactoryBean;

public class Client {
    public static void main(String[] args) {
        String address = "http://localhost:8080/services/hello";
        JaxWsProxyFactoryBean factory = new JaxWsProxyFactoryBean();
        factory.setServiceClass(HelloService.class);
        factory.setAddress(address);

        HelloService client = (HelloService) factory.create();

        System.out.println("Appel SayHello : " + client.sayHello("Yasser"));
        Person person = client.findPersonById(42);
        System.out.println("Appel FindPerson : " + person);
    }
}
