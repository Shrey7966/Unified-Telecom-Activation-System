package com.utas.subscriber.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.utas.subscriber.entity.Subscriber;

public interface SubscriberRepository extends JpaRepository<Subscriber, Long> {

	Optional<Subscriber> findByMsisdn(String msisdn);

	boolean existsByMsisdn(String msisdn);

	boolean existsBySimNumber(String simNumber);

}
