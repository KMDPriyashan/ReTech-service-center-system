package service;

import DTO.ReportBreakdownDTO;
import java.time.LocalDate;
import java.util.List;

public interface ReportService {
    List<ReportBreakdownDTO> generateReport(String reportType, LocalDate fromDate, LocalDate toDate, String status);
    boolean saveReportSnapshot(ReportBreakdownDTO snapshotDTO);
    double calculateTotalRevenue(List<ReportBreakdownDTO> rows);
    double calculateCollectedPayments(List<ReportBreakdownDTO> rows);
    double calculatePendingBalance(List<ReportBreakdownDTO> rows);
}