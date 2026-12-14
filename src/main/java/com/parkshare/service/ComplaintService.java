package com.parkshare.service;

import java.util.List;

import com.parkshare.dto.ComplaintRequestDTO;
import com.parkshare.dto.ComplaintResponseDTO;

public interface ComplaintService {

    ComplaintResponseDTO addComplaint(ComplaintRequestDTO request);

    List<ComplaintResponseDTO> getAllComplaints();

    ComplaintResponseDTO getComplaintById(Long id);

    ComplaintResponseDTO updateComplaint(Long id, ComplaintRequestDTO request);

    void deleteComplaint(Long id);
}