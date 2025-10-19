package com.banque.orchestrator.config;

import org.springframework.web.servlet.support.AbstractAnnotationConfigDispatcherServletInitializer;

public class WebInitializer extends AbstractAnnotationConfigDispatcherServletInitializer {

    // Root context: services
    @Override
    protected Class<?>[] getRootConfigClasses() {
        return new Class[] { AppConfig.class };
    }

    // Servlet context: web layer
    @Override
    protected Class<?>[] getServletConfigClasses() {
        return new Class[] { WebConfig.class };
    }

    @Override
    protected String[] getServletMappings() {
        // Mapping DispatcherServlet to "/" so every request goes through Spring
        // If this initializer is not detected, WildFly serves raw context and may return 403.
        return new String[] { "/" };
    }
}

// tail -f /home/miaritsoa/Documents/wildfly-37.0.1.Final/standalone/log/server.log
// grep -i "spring\|banque-orchestrator" /home/miaritsoa/Documents/wildfly-37.0.1.Final/standalone/log/server.log