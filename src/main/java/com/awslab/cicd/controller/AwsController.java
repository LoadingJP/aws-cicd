package com.awslab.cicd.controller;


import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

@RestController
@RequestMapping(path = "/customer")
public class AwsController {

    Map<String, Customer > customerMap = new ConcurrentHashMap<>();
    @GetMapping(path = "/{id}")
    public ResponseEntity<List<Customer>> demoController(@PathVariable("id") String id ){
        customerMap.put("CUSTOMER101", new Customer("CUSTOMER101", "JHABINDRA",
                "10300 CYPRESSWOOD DRIVE", "JHABINDRA793@gmail.com"));
        List<Customer> damn  = List.of(
                new Customer("CUSTOMER101", "JHABINDRA",
                        "10300 CYPRESSWOOD DRIVE", "JHABINDRA793@gmail.com"));


        return ResponseEntity.ok(damn);

    }

}
