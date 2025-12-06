package com.example.demo.service.impl;

import org.springframework.stereotype.Service;

import com.example.demo.dto.request.HumanRequest;
import com.example.demo.service.DataService;

@Service
public class DataServiceImpl implements DataService {
    @Override
    public String processData(HumanRequest request) {
        String ten = request.getTen();
        String tuoi = request.getTuoi();
        return ten + " " + tuoi;
    }
}