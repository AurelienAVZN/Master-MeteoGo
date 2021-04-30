package edu.uga.miage.wheaterapp.back.tools;

public class ThreadHelper extends Thread{

    public static Thread launchThread(Runnable function){
        Thread thread = new Thread(function);
        thread.start();
        return thread;
    }

    public static Thread launchThread(Runnable function, boolean isDaemon){
        Thread thread = new Thread(function);
        thread.start(); thread.setDaemon(isDaemon);
        return thread;
    }
}
