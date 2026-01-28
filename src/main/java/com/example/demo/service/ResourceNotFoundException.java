package com.example.demo.service;
import  java.io.IOException;

public class ResourceNotFoundException extends RuntimeException{
    public ResourceNotFoundException(String  entryNotFound) {

        super(entryNotFound);
    }
}
