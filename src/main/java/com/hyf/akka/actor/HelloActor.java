package com.hyf.akka.actor;

import akka.actor.AbstractActor;

public class HelloActor extends AbstractActor {
    @Override
    public Receive createReceive() {

        Receive receive = receiveBuilder().match(String.class, s -> {
            System.out.println(s);
        }).matchAny(s -> {
            System.out.println("other message");
        }).build();

        return receive;
    }

}
