package repository;

import DTO.ReportBreakdownDTO;
import db.HibernateUtil;
import entity.InvoiceEntity;
import entity.RepairHistoryEntity;
import entity.ReportSnapshotEntity;
import org.hibernate.Session;
import org.hibernate.Transaction;
import org.hibernate.query.Query;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class ReportRepository {

    public boolean saveSnapshot(ReportSnapshotEntity entity) {
        if (entity == null || entity.getReportId() == null || entity.getReportId().isBlank()) {
            return false;
        }

        Transaction transaction = null;
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            transaction = session.beginTransaction();
            session.persist(entity);
            transaction.commit();
            return true;
        } catch (Exception e) {
            if (transaction != null && transaction.isActive()) {
                transaction.rollback();
            }
            System.err.println("Error saving ReportSnapshotEntity: " + e.getMessage());
            e.printStackTrace();
            return false;
        }
    }

    public List<ReportSnapshotEntity> findSnapshots(String reportType, LocalDate fromDate, LocalDate toDate, String status) {
        StringBuilder hql = new StringBuilder("FROM ReportSnapshotEntity r WHERE 1=1");

        boolean hasStatus = status != null && !status.trim().isEmpty() && !"All".equalsIgnoreCase(status.trim());
        boolean hasFromDate = fromDate != null;
        boolean hasToDate = toDate != null;

        if (hasStatus) {
            hql.append(" AND LOWER(r.status) = LOWER(:status)");
        }
        if (hasFromDate) {
            hql.append(" AND r.recordDate >= :fromDate");
        }
        if (hasToDate) {
            hql.append(" AND r.recordDate <= :toDate");
        }

        hql.append(" ORDER BY r.recordDate DESC, r.reportId DESC");

        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            Query<ReportSnapshotEntity> query = session.createQuery(hql.toString(), ReportSnapshotEntity.class);
            if (hasStatus) {
                query.setParameter("status", status.trim());
            }
            if (hasFromDate) {
                query.setParameter("fromDate", fromDate);
            }
            if (hasToDate) {
                query.setParameter("toDate", toDate);
            }
            List<ReportSnapshotEntity> list = query.list();
            System.out.println("Loaded ReportSnapshotEntity count: " + list.size());
            return list;
        } catch (Exception e) {
            System.err.println("Error loading ReportSnapshotEntity: " + e.getMessage());
            e.printStackTrace();
            return new ArrayList<>();
        }
    }

    public List<ReportBreakdownDTO> fetchInvoiceRows(LocalDate fromDate, LocalDate toDate, String status) {
        List<ReportBreakdownDTO> rows = new ArrayList<>();
        StringBuilder hql = new StringBuilder("FROM InvoiceEntity i WHERE 1=1");

        boolean hasStatus = status != null && !status.trim().isEmpty() && !"All".equalsIgnoreCase(status.trim());
        if (hasStatus) {
            hql.append(" AND LOWER(i.paymentStatus) = LOWER(:status)");
        }
        hql.append(" ORDER BY i.invoiceId DESC");

        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            Query<InvoiceEntity> query = session.createQuery(hql.toString(), InvoiceEntity.class);
            if (hasStatus) {
                query.setParameter("status", status.trim());
            }

            List<InvoiceEntity> invoices = query.list();
            System.out.println("Loaded InvoiceEntity count: " + invoices.size());

            for (InvoiceEntity inv : invoices) {
                double net = inv.getNetTotal();
                double paid = inv.getPaidAmount();
                double balance = Math.max(0.0, inv.getBalanceAmount());

                rows.add(new ReportBreakdownDTO(
                        "RPT-" + inv.getInvoiceId(),
                        "Revenue & Payment Summary",
                        inv.getInvoiceId(),
                        null,
                        inv.getCustomerDevice(),
                        "Repair: " + inv.getRepairId() + " (" + inv.getPaymentMethod() + ")",
                        inv.getPaymentStatus(),
                        net,
                        paid,
                        balance
                ));
            }
        } catch (Exception e) {
            System.err.println("Error loading InvoiceEntity rows: " + e.getMessage());
            e.printStackTrace();
        }
        return rows;
    }

    public List<ReportBreakdownDTO> fetchRepairHistoryRows(LocalDate fromDate, LocalDate toDate, String status) {
        List<ReportBreakdownDTO> rows = new ArrayList<>();
        StringBuilder hql = new StringBuilder("FROM RepairHistoryEntity r WHERE 1=1");

        boolean hasStatus = status != null && !status.trim().isEmpty() && !"All".equalsIgnoreCase(status.trim());
        boolean hasFromDate = fromDate != null;
        boolean hasToDate = toDate != null;

        if (hasStatus) {
            hql.append(" AND LOWER(r.status) = LOWER(:status)");
        }
        if (hasFromDate) {
            hql.append(" AND r.completedDate >= :fromDate");
        }
        if (hasToDate) {
            hql.append(" AND r.completedDate <= :toDate");
        }
        hql.append(" ORDER BY r.completedDate DESC, r.repairId DESC");

        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            Query<RepairHistoryEntity> query = session.createQuery(hql.toString(), RepairHistoryEntity.class);
            if (hasStatus) {
                query.setParameter("status", status.trim());
            }
            if (hasFromDate) {
                query.setParameter("fromDate", fromDate);
            }
            if (hasToDate) {
                query.setParameter("toDate", toDate);
            }

            List<RepairHistoryEntity> historyList = query.list();
            System.out.println("Loaded RepairHistoryEntity count: " + historyList.size());

            for (RepairHistoryEntity rh : historyList) {
                rows.add(new ReportBreakdownDTO(
                        "HIS-" + rh.getRepairId(),
                        "Repair History Summary",
                        rh.getRepairId(),
                        rh.getCompletedDate(),
                        rh.getCustomerName(),
                        rh.getDeviceModel() + " - Parts: " + rh.getPartsUsed(),
                        rh.getStatus(),
                        rh.getTotalCost(),
                        rh.getTotalCost(),
                        0.0
                ));
            }
        } catch (Exception e) {
            System.err.println("Error loading RepairHistoryEntity rows: " + e.getMessage());
            e.printStackTrace();
        }
        return rows;
    }

    public List<ReportBreakdownDTO> fetchPartAllocationRows(LocalDate fromDate, LocalDate toDate, String status) {
        List<ReportBreakdownDTO> rows = new ArrayList<>();
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            // ඔයාගේ PartAllocationEntity class එකේ ඇත්ත field names වලට මේ HQL එක ගැළපෙන්න ඕන
            List<?> results = session.createQuery("FROM PartAllocationEntity").list();
            System.out.println("Loaded PartAllocationEntity count: " + results.size());
        } catch (Exception e) {
            System.err.println("Error loading PartAllocationEntity rows: " + e.getMessage());
            e.printStackTrace();
        }
        return rows;
    }
}