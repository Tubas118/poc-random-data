package com.lrock.java.maps;

public class MapException extends Exception {

    public MapException(String message) {
        super(message);
    }

    public MapException(String message, Throwable th) {
        super(message, th);
    }

}
