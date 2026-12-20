package org.example;

public class NotEmptyValidator implements Processor{

    @Override
    public String process(String input){
        if (input == null ||input.trim().isEmpty()){
            throw new  IllegalArgumentException("L'email ne doit pas etre vide!");
        }
        return input;
    }
}
