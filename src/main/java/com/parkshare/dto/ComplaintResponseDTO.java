package com.parkshare.dto;

import java.time.LocalDateTime;

import com.parkshare.enums.Complaintstatus;

import lombok.Getter;
import lombok.Setter;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class ComplaintResponseDTO {

    private Long id;
    private Long userId;
    private Long bookingId;
    private String subject;
    private String description;
    private Complaintstatus complaintStatus;
    private String adminResponse;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}