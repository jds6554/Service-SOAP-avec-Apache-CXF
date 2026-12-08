package com.example.cxf;

import com.example.cxf.impl.HelloServiceImpl;
import com.example.cxf.security.UTPasswordCallback;
import org.apache.cxf.endpoint.Server;
import org.apache.cxf.jaxws.JaxWsServerFactoryBean;
import org.apache.cxf.ws.security.wss4j.WSS4JInInterceptor;

import java.util.HashMap;
import java.util.Map;

public class SecuredServer {
    public static void main(String[] args) {
        String address = "http://localhost:8080/services/hello-secure";

        Map<String, String> users = Map.of("student", "secret123");

        Map<String, Object> inProps = new HashMap<>();
        inProps.put("action", "UsernameToken");
        inProps.put("passwordType", "PasswordText");
        inProps.put("passwordCallbackRef", new UTPasswordCallback(users));

        JaxWsServerFactoryBean factory = new JaxWsServerFactoryBean();
        factory.setServiceClass(HelloServiceImpl.class);
        factory.setAddress(address);

        Server server = factory.create();
        server.getEndpoint().getInInterceptors().add(new WSS4JInInterceptor(inProps));

        System.out.println("Service SOAP sécurisé (WS-Security) démarré sur : " + address);
        System.out.println("WSDL disponible sur : " + address + "?wsdl");
    }
}
