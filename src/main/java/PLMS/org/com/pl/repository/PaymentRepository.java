package PLMS.org.com.pl.repository;

import PLMS.org.com.pl.entity.Payment;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PaymentRepository extends JpaRepository<Payment, Long> { }