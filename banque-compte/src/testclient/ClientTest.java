package src.testclient;

import com.banque.services.HelloServiceRemote;
import com.banque.services.CompteServiceRemote; // ton 2e Remote
import javax.naming.Context;
import javax.naming.InitialContext;
import java.util.Properties;

public class ClientTest {
    public static void main(String[] args) throws Exception {
        Properties props = new Properties();
        props.put(Context.INITIAL_CONTEXT_FACTORY, "org.wildfly.naming.client.WildFlyInitialContextFactory");
        props.put(Context.PROVIDER_URL, "http-remoting://localhost:8080");
        props.put(Context.URL_PKG_PREFIXES, "org.jboss.ejb.client.naming");

        Context context = new InitialContext(props);

        // 1️⃣ Lookup du premier EJB Remote
        String jndiHello = "ejb:/banque-compte/HelloServiceBean!com.banque.services.HelloServiceRemote";
        HelloServiceRemote helloService = (HelloServiceRemote) context.lookup(jndiHello);

        String message = helloService.sayHello("Miaritsoa");
        System.out.println("📩 Réponse HelloService : " + message);

        double soldeTotal = helloService.getSoldeTotal();
        System.out.println("💰 Solde total : " + soldeTotal);

        // 2️⃣ Lookup du deuxième EJB Remote
        String jndiCompte = "ejb:/banque-compte/CompteServiceBean!com.banque.services.CompteServiceRemote";
        CompteServiceRemote compteService = (CompteServiceRemote) context.lookup(jndiCompte);

        compteService.retirer(1001, 1000);
        // System.out.prIntegerln("🏦 Solde du compte 12345 : " + soldeCompte);
    }
}
