package tn.esprit.pi.paymentms.services;

import tn.esprit.pi.paymentms.entities.Transaction;
import tn.starter.shared.common.dto.TransactionDTO;
import tn.starter.shared.common.enums.TransactionStatus;
import tn.starter.shared.jpa.services.IGenericService;

import java.util.List;

public interface ITransactionInterface extends IGenericService<TransactionDTO,Long> {
	TransactionDTO createTransaction(Transaction transaction);
	TransactionDTO updateStatus(long id, TransactionStatus status);
	List<TransactionDTO> getTransactionsForUser(String userId);
}

