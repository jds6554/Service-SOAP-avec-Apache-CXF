package com.example.cxf;

import com.example.cxf.api.HelloService;
import com.example.cxf.model.Person;
import com.example.cxf.security.ClientPasswordCallback;
import org.apache.cxf.endpoint.Client;
import org.apache.cxf.frontend.ClientProxy;
import org.apache.cxf.jaxws.JaxWsProxyFactoryBean;
import org.apache.cxf.ws.security.wss4j.WSS4JOutInterceptor;

import java.util.HashMap;
import java.util.Map;

public class SecuredClient {
    public static void main(String[] args) {
        String address = "http://localhost:8080/services/hello-secure";

        JaxWsProxyFactoryBean factory = new JaxWsProxyFactoryBean();
        factory.setServiceClass(HelloService.class);
        factory.setAddress(address);

        HelloService port = (HelloService) factory.create();

        Map<String, Object> outProps = new HashMap<>();
        outProps.put("action", "UsernameToken");
        outProps.put("user", "student");
        outProps.put("passwordType", "PasswordText");
        outProps.put("passwordCallbackRef", new ClientPasswordCallback("secret123"));

        Client client = ClientProxy.getClient(port);
        client.getOutInterceptors().add(new WSS4JOutInterceptor(outProps));

        System.out.println("Appel sécurisé SayHello : " + port.sayHello("Yasser"));
        Person person = port.findPersonById(42);
        System.out.println("Appel sécurisé FindPerson : " + person);
    }
}
