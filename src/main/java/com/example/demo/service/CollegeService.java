package com.example.demo.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.entity.College;
import com.example.demo.repository.CollegeRepository;

@Service
public class CollegeService {

    @Autowired
    CollegeRepository repo;

    // Add College
    public College saveCollege(College c) {
        return repo.save(c);
    }

    // Get All Colleges
    public List<College> getAllColleges() {
        return repo.findAll();
    }

    // Search College By Id
    public College getCollegeById(long id) {
        return repo.findById(id).orElse(null);
    }

    // Update College
    public College updateCollege(College c) {
        return repo.save(c);
    }

    // Delete College
    public String deleteCollege(long id) {

        repo.deleteById(id);

        return "College Deleted Successfully";
    }
}