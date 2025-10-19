package com.banque.services;

import jakarta.ejb.Remote;

@Remote
public interface HelloServiceRemote {
    String sayHello(String name);
    double getSoldeTotal();
}
