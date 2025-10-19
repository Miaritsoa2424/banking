package com.banque.orchestrator.service;

import com.banque.services.HelloServiceRemote;
import org.springframework.stereotype.Service;
import javax.naming.Context;
import javax.naming.InitialContext;
import javax.naming.NamingException;
import java.util.Properties;

@Service
public class HelloService {

    private HelloServiceRemote getRemoteHelloService() throws NamingException {
        Properties props = new Properties();
        props.put(Context.INITIAL_CONTEXT_FACTORY, "org.wildfly.naming.client.WildFlyInitialContextFactory");
        props.put(Context.PROVIDER_URL, "http-remoting://localhost:8080");
        props.put(Context.URL_PKG_PREFIXES, "org.jboss.ejb.client.naming");

        Context context = new InitialContext(props);
        
        String jndiName = "ejb:/banque-compte/HelloServiceBean!com.banque.services.HelloServiceRemote";
        return (HelloServiceRemote) context.lookup(jndiName);
    }

    public String sayHello(String name) {
        try {
            HelloServiceRemote remoteService = getRemoteHelloService();
            return remoteService.sayHello(name);
        } catch (NamingException e) {
            throw new RuntimeException("Erreur lors de l'appel distant: " + e.getMessage(), e);
        }
    }

    public double getSoldeTotal() {
        try {
            HelloServiceRemote remoteService = getRemoteHelloService();
            return remoteService.getSoldeTotal();
        } catch (NamingException e) {
            throw new RuntimeException("Erreur lors de la récupération du solde: " + e.getMessage(), e);
        }
    }
}
