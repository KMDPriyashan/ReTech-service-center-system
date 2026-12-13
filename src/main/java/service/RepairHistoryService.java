package service;

import DTO.RepairHistoryDTO;
import java.time.LocalDate;
import java.util.List;

public interface RepairHistoryService {
    boolean saveHistory(RepairHistoryDTO historyDTO);
    List<RepairHistoryDTO> getAllRepairHistory();
    List<RepairHistoryDTO> searchAndFilterHistory(String keyword, String status, LocalDate fromDate, LocalDate toDate);
    RepairHistoryDTO findHistoryByRepairId(String repairId);
}