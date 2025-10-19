package com.banque.services;

import jakarta.ejb.Stateless;
import jakarta.inject.Inject;
import java.util.List;

@Stateless
public class HelloServiceBean implements HelloServiceRemote {


    @Override
    public String sayHello(String name) {
        return "Hello " + name + " 👋 - depuis Jakarta EJB";
    }

    
}