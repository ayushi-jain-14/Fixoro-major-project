package com.example.demo.service;

 

import com.example.demo.model.Complaint;
import com.example.demo.repository.ComplaintRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class ComplaintService {

    private final ComplaintRepository repo;

    public ComplaintService(ComplaintRepository repo) { this.repo = repo; }

    public Complaint saveComplaint(Complaint complaint) {
        complaint.setStatus("Pending");
        complaint.setDate(LocalDateTime.now());
        return repo.save(complaint);
    }

    public List<Complaint> getAllComplaints() {
        return repo.findAll();
    }

    public List<Complaint> getComplaintsByEmail(String email) {
        return repo.findByEmail(email);
    }
    public Complaint getComplaintById(Long id){
    return repo.findById(id).orElseThrow();
}

public Complaint saveUpdatedComplaint(Complaint c){
    return repo.save(c);
}

}
