package com.dashboard.finance.service;

import com.dashboard.finance.dto.request.FinancialRecordRequest;
import com.dashboard.finance.dto.response.FinancialRecordResponse;
import com.dashboard.finance.exception.ResourceNotFoundException;
import com.dashboard.finance.model.*;
import com.dashboard.finance.repository.FinancialRecordRepository;
import com.dashboard.finance.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class FinancialRecordService {

    private final FinancialRecordRepository recordRepository;
    private final UserRepository userRepository;

    public FinancialRecordResponse createRecord(FinancialRecordRequest request, String email) {
        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("User not found"));

        FinancialRecord record = FinancialRecord.builder()
                .amount(request.getAmount())
                .type(request.getType())
                .category(request.getCategory())
                .date(request.getDate())
                .notes(request.getNotes())
                .createdBy(user)
                .build();

        return mapToResponse(recordRepository.save(record));
    }

    public List<FinancialRecordResponse> getAllRecords(TransactionType type,
                                                       Category category,
                                                       LocalDate startDate,
                                                       LocalDate endDate) {
        List<FinancialRecord> records;

        if (type != null && category != null) {
            records = recordRepository.findByTypeAndCategory(type, category);
        } else if (type != null && startDate != null && endDate != null) {
            records = recordRepository.findByTypeAndDateBetween(type, startDate, endDate);
        } else if (category != null && startDate != null && endDate != null) {
            records = recordRepository.findByCategoryAndDateBetween(category, startDate, endDate);
        } else if (type != null) {
            records = recordRepository.findByType(type);
        } else if (category != null) {
            records = recordRepository.findByCategory(category);
        } else if (startDate != null && endDate != null) {
            records = recordRepository.findByDateBetween(startDate, endDate);
        } else {
            records = recordRepository.findAll();
        }

        return records.stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }

    public FinancialRecordResponse getRecordById(Long id) {
        FinancialRecord record = recordRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Record not found"));
        return mapToResponse(record);
    }

    public FinancialRecordResponse updateRecord(Long id,
                                                FinancialRecordRequest request,
                                                String email) {
        FinancialRecord record = recordRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Record not found with id: " + id));

        record.setAmount(request.getAmount());
        record.setType(request.getType());
        record.setCategory(request.getCategory());
        record.setDate(request.getDate());
        record.setNotes(request.getNotes());

        return mapToResponse(recordRepository.save(record));
    }

    public void deleteRecord(Long id) {
        recordRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Record not found"));
        recordRepository.deleteById(id);
    }

    private FinancialRecordResponse mapToResponse(FinancialRecord record) {
        return FinancialRecordResponse.builder()
                .id(record.getId())
                .amount(record.getAmount())
                .type(record.getType())
                .category(record.getCategory())
                .date(record.getDate())
                .notes(record.getNotes())
                .createdBy(record.getCreatedBy().getFullName())
                .createdAt(record.getCreatedAt())
                .updatedAt(record.getUpdatedAt())
                .build();
    }

}