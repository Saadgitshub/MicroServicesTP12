package com.example.acme.tp12;

import com.example.acme.tp12.impl.HelloServiceImpl;
import com.example.acme.tp12.securite.UTPasswordCallback;
import com.example.acme.tp12.api.*;
import org.apache.cxf.endpoint.Server;
import org.apache.cxf.jaxws.JaxWsServerFactoryBean;
import org.apache.cxf.ws.security.wss4j.WSS4JInInterceptor;
import org.apache.wss4j.dom.WSConstants;

import java.util.HashMap;
import java.util.Map;

public class SecureServer {
    public static void main(String[] args) {
        Map<String, Object> inProps = new HashMap<>();
        inProps.put("action", "UsernameToken");
        inProps.put("passwordType", "PasswordText");
        inProps.put("passwordCallbackRef", new UTPasswordCallback(Map.of("student", "secret123")));

        WSS4JInInterceptor wssIn = new WSS4JInInterceptor(inProps);

        JaxWsServerFactoryBean factory = new JaxWsServerFactoryBean();
        factory.setServiceClass(HelloService.class); // Use interface here!
        factory.setAddress("http://localhost:8080/services/hello-secure");
        factory.setServiceBean(new HelloServiceImpl()); // Inject implementation

        Server server = factory.create();
        server.getEndpoint().getInInterceptors().add(wssIn);

        System.out.println("Secure server started!");
        System.out.println("WSDL: http://localhost:8080/services/hello-secure?wsdl");

        // Keep server running
        Object lock = new Object();
        synchronized (lock) {
            try {
                lock.wait();
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        }
    }
}