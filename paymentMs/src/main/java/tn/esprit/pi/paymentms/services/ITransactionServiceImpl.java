package tn.esprit.pi.paymentms.services;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import tn.esprit.pi.paymentms.entities.Transaction;
import tn.esprit.pi.paymentms.mappers.TransactionMapper;
import tn.esprit.pi.paymentms.repositories.TransactionRepository;
import tn.starter.shared.common.dto.TransactionDTO;
import tn.starter.shared.common.enums.TransactionStatus;
import tn.starter.shared.jpa.services.IGenericServiceImpl;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ITransactionServiceImpl extends IGenericServiceImpl<TransactionDTO,Transaction,Long> implements ITransactionInterface {
	private final TransactionRepository repository;
	private final TransactionMapper mapper;

	public TransactionDTO createTransaction(Transaction transaction) {
		//Transaction t = mapper.toEntity(transaction);
		//t.setStatus(TransactionStatus.PENDING);
		return mapper.toDto(repository.save(transaction));
	}

	public TransactionDTO updateStatus(long id, TransactionStatus status) {
		Transaction tx = repository.findById(id).orElseThrow();
		tx.setStatus(status);
		return mapper.toDto(repository.save(tx));
	}

	public List<TransactionDTO> getTransactionsForUser(String userId) {
		return repository.findByPayerUserId(userId);
	}
}
