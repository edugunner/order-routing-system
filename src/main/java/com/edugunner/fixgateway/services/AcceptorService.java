package com.edugunner.fixgateway.services;

import org.springframework.stereotype.Service;
import quickfix.*;

@Service
public class AcceptorService extends MessageCracker implements Application {

    @Override
    public void onCreate(SessionID sessionID) {

    }

    @Override
    public void onLogon(SessionID sessionID) {

    }

    @Override
    public void onLogout(SessionID sessionID) {

    }

    @Override
    public void toAdmin(Message message, SessionID sessionID) {

    }

    @Override
    public void fromAdmin(Message message, SessionID sessionID) {

    }

    @Override
    public void toApp(Message message, SessionID sessionID) {

    }

    @Override
    public void fromApp(Message message, SessionID sessionID) throws UnsupportedMessageType, IncorrectTagValue, FieldNotFound {
        crack(message, sessionID);
    }
}
