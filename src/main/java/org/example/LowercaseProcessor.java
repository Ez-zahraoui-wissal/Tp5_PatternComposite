package org.example;

public class LowercaseProcessor implements Processor {

    @Override
    public String process(String input) {
        return input.toLowerCase();
    }
}
