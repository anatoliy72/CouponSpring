package com.banhap.phase_1;

import java.util.ArrayList;
import java.util.List;

public final class Logger {

    private static Logger instance;

    private final static List<Log> logs = new ArrayList<>();

    private Logger(){
        System.out.println("Logger created a first times");
    }

    public static Logger getInstance(){

        if (instance == null){
            instance = new Logger();
        }
        return instance;
    }

    public static List<Log> getLogs() {
        return logs;
    }

    public static void addLog(Log log ){
        logs.add(log);
    }

    public static void  display(){

        System.out.println("-------------------- Logger ------------------------");
        for (Log log: logs) {

            System.out.println("\t" + logs);

        }
        System.out.println("-------------------- Logger ------------------------");
    }

    @Override
    public String toString() {
        return "Logger{}";
    }

}
