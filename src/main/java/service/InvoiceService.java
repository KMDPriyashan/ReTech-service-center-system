package service;

import DTO.InvoiceDTO;
import java.util.List;

public interface InvoiceService {
    boolean saveInvoice(InvoiceDTO invoiceDTO);
    boolean updatePayment(InvoiceDTO invoiceDTO);
    boolean deleteInvoiceById(String invoiceId);
    InvoiceDTO findInvoiceById(String invoiceId);
    List<InvoiceDTO> getAllInvoices();
    double getAllocatedPartsTotalByRepairId(String repairId);
}