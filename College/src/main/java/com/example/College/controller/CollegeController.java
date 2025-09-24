package com.example.College.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.example.College.entity.College;
import com.example.College.service.CollegeService;

@RestController
public class CollegeController {
    
    @Autowired
    private CollegeService itservice;
    
    // Create
    @PostMapping("/addCollege")
    public College regClg(@RequestBody College clg) {
        return itservice.addCollege(clg);
    }
    
    // Read
    @GetMapping("/getColleges")
    public List<College> getAllColleges() {
        return itservice.getColleges();
    }
    
    // Delete
    @DeleteMapping("/college/{id}")
    public ResponseEntity<String> deleteClg(@PathVariable("id") Long id) {
        if (itservice.existsById(id)) {
            itservice.deleteCollege(id);
            return ResponseEntity.ok("College deleted successfully.");
        } else {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("College with ID " + id + " not found.");
        }
    }
    
    // Update
    @PutMapping("/updateCollege")
    public ResponseEntity<?> updateIt(@RequestBody College item) {
        if (itservice.existsById(item.getCollegeID())) {
            College updatedClg = itservice.updateCollege(item);
            return ResponseEntity.ok(updatedClg);
        } else {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                                 .body("College with ID " + item.getCollegeID() + " not found.");
        }
    }
}
