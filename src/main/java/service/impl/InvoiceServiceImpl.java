package service.impl;

import DTO.InvoiceDTO;
import entity.InvoiceEntity;
import repository.InvoiceRepository;
import service.InvoiceService;

import java.util.ArrayList;
import java.util.List;

public class InvoiceServiceImpl implements InvoiceService {

    private final InvoiceRepository invoiceRepository = new InvoiceRepository();

    @Override
    public boolean saveInvoice(InvoiceDTO dto) {
        if (dto == null || dto.getInvoiceId() == null || dto.getInvoiceId().isBlank()) {
            return false;
        }

        double netTotal = Math.max(0.0, (dto.getPartsTotal() + dto.getServiceFee()) - dto.getDiscount());
        double balance = netTotal - dto.getPaidAmount();
        String status = resolvePaymentStatus(netTotal, dto.getPaidAmount());

        InvoiceEntity entity = new InvoiceEntity(
                dto.getInvoiceId().trim(),
                dto.getRepairId(),
                dto.getCustomerDevice(),
                dto.getPartsTotal(),
                dto.getServiceFee(),
                dto.getDiscount(),
                netTotal,
                dto.getPaidAmount(),
                balance,
                dto.getPaymentMethod(),
                status,
                dto.getNotes()
        );

        return invoiceRepository.save(entity);
    }

    @Override
    public boolean updatePayment(InvoiceDTO dto) {
        if (dto == null || dto.getInvoiceId() == null || dto.getInvoiceId().isBlank()) {
            return false;
        }

        double netTotal = Math.max(0.0, (dto.getPartsTotal() + dto.getServiceFee()) - dto.getDiscount());
        double balance = netTotal - dto.getPaidAmount();
        String status = resolvePaymentStatus(netTotal, dto.getPaidAmount());

        InvoiceEntity entity = new InvoiceEntity(
                dto.getInvoiceId().trim(),
                dto.getRepairId(),
                dto.getCustomerDevice(),
                dto.getPartsTotal(),
                dto.getServiceFee(),
                dto.getDiscount(),
                netTotal,
                dto.getPaidAmount(),
                balance,
                dto.getPaymentMethod(),
                status,
                dto.getNotes()
        );

        return invoiceRepository.update(entity);
    }

    @Override
    public boolean deleteInvoiceById(String invoiceId) {
        if (invoiceId == null || invoiceId.isBlank()) {
            return false;
        }
        return invoiceRepository.deleteById(invoiceId.trim());
    }

    @Override
    public InvoiceDTO findInvoiceById(String invoiceId) {
        if (invoiceId == null || invoiceId.isBlank()) {
            return null;
        }
        InvoiceEntity entity = invoiceRepository.findById(invoiceId.trim());
        return entity != null ? toDTO(entity) : null;
    }

    @Override
    public List<InvoiceDTO> getAllInvoices() {
        List<InvoiceEntity> entities = invoiceRepository.findAll();
        List<InvoiceDTO> dtos = new ArrayList<>();

        if (entities != null) {
            for (InvoiceEntity entity : entities) {
                dtos.add(toDTO(entity));
            }
        }
        return dtos;
    }

    @Override
    public double getAllocatedPartsTotalByRepairId(String repairId) {
        if (repairId == null || repairId.isBlank()) {
            return 0.0;
        }
        return invoiceRepository.sumAllocatedPartsByRepairId(repairId.trim());
    }

    private String resolvePaymentStatus(double netTotal, double paidAmount) {
        if (netTotal > 0 && paidAmount >= netTotal) {
            return "Paid";
        } else if (paidAmount > 0) {
            return "Partially Paid";
        }
        return "Pending";
    }

    private InvoiceDTO toDTO(InvoiceEntity entity) {
        return new InvoiceDTO(
                entity.getInvoiceId(),
                entity.getRepairId(),
                entity.getCustomerDevice(),
                entity.getPartsTotal(),
                entity.getServiceFee(),
                entity.getDiscount(),
                entity.getNetTotal(),
                entity.getPaidAmount(),
                entity.getBalanceAmount(),
                entity.getPaymentMethod(),
                entity.getPaymentStatus(),
                entity.getNotes()
        );
    }
}