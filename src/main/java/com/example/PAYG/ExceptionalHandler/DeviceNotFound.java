package com.example.PAYG.ExceptionalHandler;

public class DeviceNotFound extends RuntimeException{
    public DeviceNotFound(String message){
        super(message);
    }
}
