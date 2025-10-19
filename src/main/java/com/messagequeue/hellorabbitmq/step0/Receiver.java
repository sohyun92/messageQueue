package com.messagequeue.hellorabbitmq.step0;

import org.springframework.stereotype.Component;

@Component
public class Receiver {
    public void receiverMessage(String message){
        System.out.println("[#] Receive: "+ message);
    }
}
