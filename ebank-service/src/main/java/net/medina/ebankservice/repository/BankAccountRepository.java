package net.medina.ebankservice.repository;

import net.medina.ebankservice.entities.BankAccount;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface BankAccountRepository extends JpaRepository<BankAccount, String> {
  List<BankAccount> findBycustomerId(Long id);
}
