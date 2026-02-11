package com.nexsol.tpa.client.example;

import org.springframework.stereotype.Component;

import com.nexsol.tpa.client.example.model.ExampleClientResult;

@Component
public class ExampleClient {

    private final ExampleApi exampleApi;

    public ExampleClient(ExampleApi exampleApi) {
        this.exampleApi = exampleApi;
    }

    public ExampleClientResult example(String exampleParameter) {
        ExampleRequestDto request = new ExampleRequestDto(exampleParameter);
        return exampleApi.example(request).toResult();
    }
}
