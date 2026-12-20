package org.example;

public class TrimProcessor implements Processor {

    @Override
    public String process(String input) {
        return input.trim();
    }
}
