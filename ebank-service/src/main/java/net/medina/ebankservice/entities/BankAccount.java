package net.medina.ebankservice.entities;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Transient;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.*;
import net.medina.ebankservice.model.Customer;
//import org.springframework.data.annotation.Id;

import java.util.Date;


@Entity
@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class BankAccount {
    @Id
    private String id;
    private Date createAt;
    private double  balance;
    private String type;
    private long customerId;
    @Transient
    private Customer customer;

}
