package com.payment.ledger.repository;

import com.payment.ledger.entity.AccountBalance;
import lombok.NonNull;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface IAccountBalanceRepository extends JpaRepository<AccountBalance, Integer> {
    Optional<AccountBalance> findById(@NonNull Integer id);
}
