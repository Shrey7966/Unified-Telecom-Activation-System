package com.utas.subscriber.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.utas.subscriber.entity.Activation;

public interface ActivationRepository extends JpaRepository<Activation, Long> {

}
