package com.hyf.akka;

import akka.actor.ActorRef;
import akka.actor.ActorSystem;
import akka.actor.Props;
import com.hyf.akka.actor.HelloActor;

public class Hello {
    public static void main(String[] args) throws InterruptedException {
        ActorSystem system = ActorSystem.create();

        ActorRef actorRef = system.actorOf(Props.create(HelloActor.class), "hello");
        actorRef.tell("hello world", actorRef);

        Thread.sleep(5000L);

        system.terminate();
    }
}
