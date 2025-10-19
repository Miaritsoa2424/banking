package com.banque.services;

import javax.ejb.Remote;

@Remote
public interface HelloServiceRemote {
    String sayHello(String name);
    double getSoldeTotal();
}
