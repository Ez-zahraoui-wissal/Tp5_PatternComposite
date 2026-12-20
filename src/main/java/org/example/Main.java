package org.example;

public class Main {
    public static void main(String[] args) {
        Processor pipeline = new EmailPipelineBuilder()
                .notEmpty()
                .trim()
                .toLowerCase()
                .removeSpaces()
                .regex("^[a-z0-9._%+-]+@[a-z0-9.-]+\\.[a-z]{2,}$")
                .build();

        String result = pipeline.process(" TEST .email@ example.com ");

        System.out.println("Email final :" + result);
    }
}