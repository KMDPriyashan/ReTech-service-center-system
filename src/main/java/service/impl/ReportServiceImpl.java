package service.impl;

import DTO.ReportBreakdownDTO;
import entity.ReportSnapshotEntity;
import repository.ReportRepository;
import service.ReportService;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class ReportServiceImpl implements ReportService {

    private final ReportRepository reportRepository = new ReportRepository();

    @Override
    public List<ReportBreakdownDTO> generateReport(String reportType, LocalDate fromDate, LocalDate toDate, String status) {
        List<ReportBreakdownDTO> rows = new ArrayList<>();
        String normalizedType = reportType == null ? "Revenue & Payment Summary" : reportType.trim();

        switch (normalizedType) {
            case "Repair History Summary":
                rows.addAll(reportRepository.fetchRepairHistoryRows(fromDate, toDate, status));
                break;
            case "Spare Parts Usage":
                rows.addAll(reportRepository.fetchPartAllocationRows(fromDate, toDate, status));
                break;
            case "Saved Snapshots":
                List<ReportSnapshotEntity> snapshots = reportRepository.findSnapshots(normalizedType, fromDate, toDate, status);
                for (ReportSnapshotEntity entity : snapshots) {
                    rows.add(toDTO(entity));
                }
                break;
            case "Revenue & Payment Summary":
            default:
                rows.addAll(reportRepository.fetchInvoiceRows(fromDate, toDate, status));
                break;
        }

        return rows;
    }

    @Override
    public boolean saveReportSnapshot(ReportBreakdownDTO dto) {
        if (dto == null || dto.getReportId() == null || dto.getReportId().isBlank()) {
            return false;
        }

        ReportSnapshotEntity entity = new ReportSnapshotEntity(
                dto.getReportId().trim(),
                dto.getReportType(),
                dto.getReferenceId(),
                dto.getRecordDate(),
                dto.getCategoryOrCustomer(),
                dto.getDescription(),
                dto.getStatus(),
                dto.getAmount(),
                dto.getCollectedAmount(),
                dto.getPendingAmount()
        );

        return reportRepository.saveSnapshot(entity);
    }

    @Override
    public double calculateTotalRevenue(List<ReportBreakdownDTO> rows) {
        if (rows == null || rows.isEmpty()) {
            return 0.0;
        }
        double total = 0.0;
        for (ReportBreakdownDTO row : rows) {
            total += row.getAmount();
        }
        return total;
    }

    @Override
    public double calculateCollectedPayments(List<ReportBreakdownDTO> rows) {
        if (rows == null || rows.isEmpty()) {
            return 0.0;
        }
        double collected = 0.0;
        for (ReportBreakdownDTO row : rows) {
            collected += row.getCollectedAmount();
        }
        return collected;
    }

    @Override
    public double calculatePendingBalance(List<ReportBreakdownDTO> rows) {
        if (rows == null || rows.isEmpty()) {
            return 0.0;
        }
        double pending = 0.0;
        for (ReportBreakdownDTO row : rows) {
            pending += row.getPendingAmount();
        }
        return pending;
    }

    private ReportBreakdownDTO toDTO(ReportSnapshotEntity entity) {
        return new ReportBreakdownDTO(
                entity.getReportId(),
                entity.getReportType(),
                entity.getReferenceId(),
                entity.getRecordDate(),
                entity.getCategoryOrCustomer(),
                entity.getDescription(),
                entity.getStatus(),
                entity.getAmount(),
                entity.getCollectedAmount(),
                entity.getPendingAmount()
        );
    }
}