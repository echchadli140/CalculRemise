package ma.ehei.gi4.service;

import ma.ehei.gi4.model.Transaction;

public interface TransactionService {
    Long save(Transaction t);       // retourne l'id généré
    Transaction findById(Long id);  // nouveau
    void update(Long id, double montantApres);
    void deleteById(Long id);
}