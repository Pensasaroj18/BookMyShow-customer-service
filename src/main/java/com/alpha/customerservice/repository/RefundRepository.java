package com.alpha.customerservice.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.alpha.customerservice.entity.Refund;

public interface RefundRepository extends JpaRepository<Refund, Integer> {

    Optional<Refund> findByTicketId(int ticketId);
}
