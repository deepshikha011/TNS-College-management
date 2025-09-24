package com.example.College.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.College.entity.College;
import com.example.College.repository.CollegeRepo;

@Service
public class CollegeService {
    
    @Autowired
    private CollegeRepo crepo;
    
    // Insert
    public College addCollege(College col) {
        return crepo.save(col);
    }
    
    // Retrieve all
    public List<College> getColleges() {
        return crepo.findAll();
    }
    
    // Delete
    public void deleteCollege(Long id) {
        crepo.deleteById(id);
    }
    
    // Update
    public College updateCollege(College item) {
        Optional<College> optionalCollege = crepo.findById(item.getCollegeID());
        if (optionalCollege.isPresent()) {
            College existing = optionalCollege.get();
            existing.setClgName(item.getClgName());
            existing.setLocation(item.getLocation());
            return crepo.save(existing);
        }
        return null;
    }
    
    public boolean existsById(Long id) {
        return crepo.existsById(id);
    }
}
