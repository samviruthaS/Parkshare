package com.parkshare.service;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import com.parkshare.dto.ComplaintRequestDTO;
import com.parkshare.dto.ComplaintResponseDTO;
import com.parkshare.entity.Booking;
import com.parkshare.entity.Complaint;
import com.parkshare.entity.User;
import com.parkshare.enums.Complaintstatus;
import com.parkshare.repository.BookingRepository;
import com.parkshare.repository.ComplaintRepository;
import com.parkshare.repository.UserRepository;

@Service
public class ComplaintServiceImpl implements ComplaintService {

    private final ComplaintRepository complaintRepository;
    private final UserRepository userRepository;
    private final BookingRepository bookingRepository;

    public ComplaintServiceImpl(
            ComplaintRepository complaintRepository,
            UserRepository userRepository,
            BookingRepository bookingRepository) {

        this.complaintRepository = complaintRepository;
        this.userRepository = userRepository;
        this.bookingRepository = bookingRepository;
    }

    @Override
    @Transactional
    public ComplaintResponseDTO addComplaint(
            ComplaintRequestDTO request) {

        User user = userRepository.findById(request.getUserId())
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "User not found"));

        Booking booking = bookingRepository.findById(request.getBookingId())
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Booking not found"));

        Complaint complaint = new Complaint();

        complaint.setUser(user);
        complaint.setBooking(booking);
        complaint.setSubject(request.getSubject());
        complaint.setDescription(request.getDescription());
        complaint.setComplaintStatus(Complaintstatus.OPEN);
        complaint.setCreatedAt(LocalDateTime.now());

        Complaint savedComplaint = complaintRepository.save(complaint);

        return convertToResponse(savedComplaint);
    }

    @Override
    public List<ComplaintResponseDTO> getAllComplaints() {

        return complaintRepository.findAll()
                .stream()
                .map(this::convertToResponse)
                .toList();
    }

    @Override
    public ComplaintResponseDTO getComplaintById(Long id) {

        Complaint complaint = complaintRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Complaint not found"));

        return convertToResponse(complaint);
    }

    @Override
    @Transactional
    public ComplaintResponseDTO updateComplaint(
            Long id, ComplaintRequestDTO request) {

        Complaint complaint = complaintRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Complaint not found"));

        User user = userRepository.findById(request.getUserId())
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "User not found"));

        Booking booking = bookingRepository.findById(request.getBookingId())
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Booking not found"));

        complaint.setUser(user);
        complaint.setBooking(booking);
        complaint.setSubject(request.getSubject());
        complaint.setDescription(request.getDescription());
        complaint.setUpdatedAt(LocalDateTime.now());

        Complaint updatedComplaint = complaintRepository.save(complaint);

        return convertToResponse(updatedComplaint);
    }

    @Override
    public void deleteComplaint(Long id) {

        Complaint complaint = complaintRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Complaint not found"));

        complaintRepository.delete(complaint);
    }

    private ComplaintResponseDTO convertToResponse(Complaint complaint) {

        return new ComplaintResponseDTO(
                complaint.getId(),
                complaint.getUser().getId(),
                complaint.getBooking().getId(),
                complaint.getSubject(),
                complaint.getDescription(),
                complaint.getComplaintStatus(),
                complaint.getAdminResponse(),
                complaint.getCreatedAt(),
                complaint.getUpdatedAt()
        );
    }
}