package net.medina.ebankservice.services;

import net.medina.ebankservice.entities.BankAccount;
import net.medina.ebankservice.feign.CustomerRestClient;
import net.medina.ebankservice.model.Customer;
import net.medina.ebankservice.repository.BankAccountRepository;
import org.springframework.ai.mcp.annotation.McpTool;
import org.springframework.ai.mcp.annotation.McpToolParam;
import org.springframework.stereotype.Service;

import java.util.Date;
import java.util.List;
import java.util.UUID;


@Service
public class EbankService {
    private BankAccountRepository accountRepository;
    private CustomerRestClient customerRestClient;
    public EbankService(BankAccountRepository accountRepository,CustomerRestClient customerRestClient) {
        this.accountRepository = accountRepository;
        this.customerRestClient = customerRestClient;
    }
    @McpTool(description = "Get all Bank Account")
    public List<BankAccount> getAllBankAccounts() {
        return accountRepository.findAll();
    }

    @McpTool(description = "Get all Bank Account by ID")
    public BankAccount getBankAccountById(@McpToolParam(description = "The account ID") String id){
        BankAccount bankAccount = accountRepository.findById(id).orElseThrow(()-> new RuntimeException("Bank account not found"));
        bankAccount.setCustomer(customerRestClient.getCustomerById(bankAccount.getCustomerId()));
        return bankAccount;
    }
    @McpTool(description = "Save a new Bank Account")
    public BankAccount save(@McpToolParam(description = "The bank account information") BankAccount bankAccount){
        try{
            Customer customer = customerRestClient.getCustomerById(bankAccount.getCustomerId());
            bankAccount.setId(UUID.randomUUID().toString());
            bankAccount.setCreateAt(new Date());
            return accountRepository.save(bankAccount);
        }catch(Exception e){
            throw new RuntimeException(e.getMessage());
        }

    }
}
