package org.example;

public class RegexValidator implements Processor {

    private final String regex;

    public RegexValidator(String regex) {
        this.regex = regex;
    }

    @Override
    public String process(String input) {
        if(!input.matches(regex)){
            throw new IllegalArgumentException("Format email invalid!");
        }
        return input;
    }
}
