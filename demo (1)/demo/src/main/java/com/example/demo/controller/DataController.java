package com.example.demo.controller;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.example.demo.dto.request.HumanRequest;
import com.example.demo.service.DataService;
import lombok.RequiredArgsConstructor;


@RestController
@RequiredArgsConstructor
@RequestMapping("/api/v1/datas")
public class DataController {
    private final DataService dataService;

    @PostMapping("/data")
    public String getData(
        @RequestBody HumanRequest request) {
        return dataService.processData(request);
    }
}
