package com.fitgen.supportservice.repository;

import com.fitgen.supportservice.model.entity.Complaint;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.UUID;

@Repository
public interface Supportrepo extends JpaRepository<Complaint, UUID> {
    Complaint findByComplaintId(UUID complaintId);
    List<Complaint> findAllByUserId(Long userId);
}
