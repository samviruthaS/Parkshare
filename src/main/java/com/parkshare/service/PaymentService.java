package com.parkshare.service;

import java.util.List;

import com.parkshare.dto.PaymentRequestDTO;
import com.parkshare.dto.PaymentResponseDTO;

public interface PaymentService {

    PaymentResponseDTO addPayment(PaymentRequestDTO request);

    List<PaymentResponseDTO> getAllPayments();

    PaymentResponseDTO getPaymentById(Long id);

    PaymentResponseDTO updatePayment(Long id, PaymentRequestDTO request);

    void deletePayment(Long id);
}