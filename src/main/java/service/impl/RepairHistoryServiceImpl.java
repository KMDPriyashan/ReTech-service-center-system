package service.impl;

import DTO.RepairHistoryDTO;
import entity.RepairHistoryEntity;
import repository.RepairHistoryRepository;
import service.RepairHistoryService;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class RepairHistoryServiceImpl implements RepairHistoryService {

    private final RepairHistoryRepository historyRepository = new RepairHistoryRepository();

    @Override
    public boolean saveHistory(RepairHistoryDTO dto) {
        if (dto == null || dto.getRepairId() == null || dto.getRepairId().isBlank()) {
            return false;
        }

        RepairHistoryEntity entity = new RepairHistoryEntity(
                dto.getRepairId().trim(),
                dto.getCustomerName(),
                dto.getDeviceModel(),
                dto.getTechnician(),
                dto.getStatus(),
                dto.getCompletedDate(),
                dto.getPartsUsed(),
                dto.getTotalCost(),
                dto.getPaymentSummary(),
                dto.getServiceNotes()
        );

        return historyRepository.save(entity);
    }

    @Override
    public List<RepairHistoryDTO> getAllRepairHistory() {
        List<RepairHistoryEntity> entities = historyRepository.findAll();
        List<RepairHistoryDTO> dtos = new ArrayList<>();

        if (entities != null) {
            for (RepairHistoryEntity entity : entities) {
                dtos.add(toDTO(entity));
            }
        }
        return dtos;
    }

    @Override
    public List<RepairHistoryDTO> searchAndFilterHistory(String keyword, String status, LocalDate fromDate, LocalDate toDate) {
        List<RepairHistoryEntity> entities = historyRepository.findFiltered(keyword, status, fromDate, toDate);
        List<RepairHistoryDTO> dtos = new ArrayList<>();

        if (entities != null) {
            for (RepairHistoryEntity entity : entities) {
                dtos.add(toDTO(entity));
            }
        }
        return dtos;
    }

    @Override
    public RepairHistoryDTO findHistoryByRepairId(String repairId) {
        if (repairId == null || repairId.isBlank()) {
            return null;
        }
        RepairHistoryEntity entity = historyRepository.findById(repairId.trim());
        return entity != null ? toDTO(entity) : null;
    }

    private RepairHistoryDTO toDTO(RepairHistoryEntity entity) {
        return new RepairHistoryDTO(
                entity.getRepairId(),
                entity.getCustomerName(),
                entity.getDeviceModel(),
                entity.getTechnician(),
                entity.getStatus(),
                entity.getCompletedDate(),
                entity.getPartsUsed(),
                entity.getTotalCost(),
                entity.getPaymentSummary(),
                entity.getServiceNotes()
        );
    }
}