// src/main/java/com/edugunner/fixgateway/app/FixGatewayApplication.java
package com.edugunner.fixgateway.app;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.core.io.ClassPathResource;
import quickfix.*;
import quickfix.FileStoreFactory;
import quickfix.ScreenLogFactory;
import quickfix.DefaultMessageFactory;
import quickfix.SocketAcceptor;

import java.io.IOException;
import java.io.InputStream;

@SpringBootApplication
public class FixGatewayApplication extends MessageCracker implements Application {

    public static void main(String[] args) {
        SpringApplication.run(FixGatewayApplication.class, args);
    }

    @Bean(initMethod = "start", destroyMethod = "stop")
    public SocketAcceptor socketAcceptor() throws ConfigError, IOException {
        SessionSettings settings = loadSessionSettings();
        return new SocketAcceptor(
                this,
                new FileStoreFactory(settings),
                settings,
                new ScreenLogFactory(settings),
                new DefaultMessageFactory()
        );
    }

    private SessionSettings loadSessionSettings() throws IOException, ConfigError {
        ClassPathResource resource = new ClassPathResource("quickfix-acceptor.cfg");
        try (InputStream inputStream = resource.getInputStream()) {
            return new SessionSettings(inputStream);
        }
    }

    @Override public void onCreate(SessionID sessionID) {}
    @Override public void onLogon(SessionID sessionID) {}
    @Override public void onLogout(SessionID sessionID) {}
    @Override public void toAdmin(Message message, SessionID sessionID) {}
    @Override public void fromAdmin(Message message, SessionID sessionID) throws FieldNotFound, IncorrectDataFormat, IncorrectTagValue, RejectLogon {}
    @Override public void toApp(Message message, SessionID sessionID) throws DoNotSend {}
    @Override public void fromApp(Message message, SessionID sessionID) throws FieldNotFound, IncorrectDataFormat, IncorrectTagValue, UnsupportedMessageType {}
}