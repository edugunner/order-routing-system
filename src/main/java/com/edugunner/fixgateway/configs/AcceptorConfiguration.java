package com.edugunner.fixgateway.configs;

import com.edugunner.fixgateway.services.AcceptorService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import quickfix.*;

@Configuration
public class AcceptorConfiguration {

    @Autowired
    private AcceptorService acceptorService;

    @Bean
    public DefaultMessageFactory messageFactory() {
        return new DefaultMessageFactory();
    }

    @Bean
    public SessionSettings sessionSettings() throws ConfigError {
        return new SessionSettings("quickfix-acceptor.cfg");
    }

    @Bean
    public LogFactory logFactory() {
        return new ScreenLogFactory();
    }

    @Bean
    public MessageStoreFactory messageStoreFactory() {
        return new MemoryStoreFactory();
    }

    @Bean
    public Acceptor initiator(MessageStoreFactory messageStoreFactory,
                              SessionSettings sessionSettings,
                              LogFactory logFactory,
                              MessageFactory messageFactory) throws ConfigError {
        SocketAcceptor socketAcceptor = new SocketAcceptor(acceptorService, messageStoreFactory, sessionSettings, logFactory, messageFactory);
        socketAcceptor.start();
        return socketAcceptor;
    }
}
