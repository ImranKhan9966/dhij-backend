package com.dhij.app.com.dhij.app.controller;
import com.dhij.app.com.dhij.app.model.Helper;
import com.dhij.app.com.dhij.app.repository.HelperRepository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Arrays;
import java.util.List;

@RestController
@RequestMapping("/helpers")
public class HelperController {

    @Autowired
    private HelperRepository helperRepository;

    // Get all helpers
    @GetMapping
    public List<Helper> getAllHelpers() {
        return helperRepository.findAll();
    }

    // Add a new helper
    @PostMapping("/add")
    public Helper addHelper(@RequestBody Helper helper) {
        return helperRepository.save(helper);
    }

    // Get helper by id
    @GetMapping("/{id}")
    public Helper getHelperById(@PathVariable Integer id) {
        return helperRepository.findById(id).orElse(null);
    }
}