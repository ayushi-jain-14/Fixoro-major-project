package com.example.demo.controller;

import com.example.demo.model.Complaint;
import com.example.demo.service.ComplaintService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/complaints")
@CrossOrigin("*")
public class ComplaintController {

    @Autowired
    private ComplaintService service;

    // ✅ GET ALL COMPLAINTS
    @GetMapping
    public List<Complaint> getAllComplaints() {
        return service.getAllComplaints();
    }

    // ✅ ADD COMPLAINT (IMPORTANT FIX)
    @PostMapping(value = "/add", consumes = "application/json", produces = "application/json")
    public Complaint addComplaint(@RequestBody Complaint complaint) {
        return service.saveComplaint(complaint);
    }

    // ✅ GET COMPLAINTS BY EMAIL
    @GetMapping("/email/{email}")
    public List<Complaint> getByEmail(@PathVariable String email) {
        return service.getComplaintsByEmail(email);
    }

    @PutMapping("/{id}/status")
    public Complaint updateStatus(
            @PathVariable Long id,
            @RequestParam String status) {

        Complaint c = service.getComplaintById(id);
        c.setStatus(status);
        return service.saveUpdatedComplaint(c);
    }

}
