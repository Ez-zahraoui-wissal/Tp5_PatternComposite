package org.example;

public class RemoveSpacesProcessor implements Processor {
    @Override
    public String process(String input) {
        return input.replaceAll("\\+s", "");
    }
}
