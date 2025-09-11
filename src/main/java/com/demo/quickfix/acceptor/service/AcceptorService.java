package com.demo.quickfix.acceptor.service;

import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import quickfix.*;
import quickfix.field.*;
import quickfix.fix42.ExecutionReport;
import quickfix.fix42.NewOrderSingle;

import java.time.LocalDateTime;

@Slf4j
@Service
public class AcceptorService extends MessageCracker implements Application {

    @Override
    public void onCreate(SessionID sessionID) {
        log.info("Session created {}", sessionID);
    }

    @Override
    public void onLogon(SessionID sessionID) {
        log.info("Logon successful {}", sessionID);
    }

    @Override
    public void onLogout(SessionID sessionID) {
        log.info("Logout successful {}", sessionID);
    }

    @Override
    public void toAdmin(Message message, SessionID sessionID) {
        log.info("To admin {}", sessionID);
    }

    @Override
    public void fromAdmin(Message message, SessionID sessionID) {
        log.info("From admin {}", sessionID);
    }

    @Override
    public void toApp(Message message, SessionID sessionID) {
        log.info("Sending Message {}", message);
    }

    @Override
    public void fromApp(Message message, SessionID sessionID) throws UnsupportedMessageType, IncorrectTagValue, FieldNotFound {
        crack(message, sessionID);
    }

    @Handler
    public void onMessage(NewOrderSingle newOrderSingle, SessionID sessionID) throws FieldNotFound, SessionNotFound {
        log.info("Received NewOrderSingle {}", newOrderSingle);

        String clOrdID = newOrderSingle.getClOrdID().getValue();
        char side = newOrderSingle.getSide().getValue();
        double orderQty = newOrderSingle.getOrderQty().getValue();
        String symbol = newOrderSingle.getSymbol().getValue();

        ExecutionReport execReport = new ExecutionReport(
                new OrderID("ORDER-" + System.currentTimeMillis()),
                new ExecID("EXEC-" + System.currentTimeMillis()),
                new ExecTransType(ExecTransType.NEW),
                new ExecType(ExecType.NEW),
                new OrdStatus(OrdStatus.NEW),
                new Symbol(symbol),
                new Side(side),
                new LeavesQty(orderQty),
                new CumQty(0),
                new AvgPx(0)
        );

        execReport.set(new ClOrdID(clOrdID));
        execReport.set(new TransactTime(LocalDateTime.now()));

        Session.sendToTarget(execReport, sessionID);
        System.out.println("Sent ExecutionReport (NEW) to Banzai: " + execReport);
    }
}