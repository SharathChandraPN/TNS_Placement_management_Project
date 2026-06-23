package com.example.demo.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.example.demo.entity.College;
import com.example.demo.service.CollegeService;

@RestController
public class CollegeController {

    @Autowired
    CollegeService service;

    // Add College
    @PostMapping("/saveCollege")
    public College saveCollege(@RequestBody College c) {
        return service.saveCollege(c);
    }

    // Get All Colleges
    @GetMapping("/colleges")
    public List<College> getColleges() {
        return service.getAllColleges();
    }

    // Search College By Id
    @GetMapping("/college/{id}")
    public College getCollege(@PathVariable long id) {
        return service.getCollegeById(id);
    }

    // Update College
    @PutMapping("/updateCollege")
    public College updateCollege(@RequestBody College c) {
        return service.updateCollege(c);
    }

    // Delete College
    @DeleteMapping("/deleteCollege/{id}")
    public String deleteCollege(@PathVariable long id) {
        return service.deleteCollege(id);
    }
}