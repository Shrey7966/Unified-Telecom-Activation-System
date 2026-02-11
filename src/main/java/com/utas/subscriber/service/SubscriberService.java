package com.utas.subscriber.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.utas.subscriber.dto.ActivateSubscriberRequest;
import com.utas.subscriber.dto.ActivationStatusResponse;
import com.utas.subscriber.dto.CreateSubscriberRequest;
import com.utas.subscriber.dto.CreateSubscriberResponse;
import com.utas.subscriber.entity.Activation;
import com.utas.subscriber.entity.ActivationStatus;
import com.utas.subscriber.entity.Subscriber;
import com.utas.subscriber.repository.ActivationRepository;
import com.utas.subscriber.repository.SubscriberRepository;
import org.springframework.transaction.annotation.Transactional;


@Service
public class SubscriberService {

	private final SubscriberRepository subscriberRepo;
	private final ActivationRepository activationRepo;

	public SubscriberService(SubscriberRepository subscriberRepo, ActivationRepository activationRepo) {
		super();
		this.subscriberRepo = subscriberRepo;
		this.activationRepo = activationRepo;
	}

	@Transactional
	public CreateSubscriberResponse createSubscriber(CreateSubscriberRequest request) {

		if (subscriberRepo.existsByMsisdn(request.getMsisdn())) {
			throw new IllegalArgumentException("MSISDN already exists");
		}

		if (subscriberRepo.existsBySimNumber(request.getSimNumber())) {
			throw new IllegalArgumentException("Sim Number already exists");
		}

		Subscriber subscriber = new Subscriber();

		subscriber.setMsisdn(request.getMsisdn());
		subscriber.setSimNumber(request.getSimNumber());
		subscriber.setPlanId(request.getPlanId());
		subscriber.setFirstName(request.getFirstName());
		subscriber.setLastName(request.getLastName());
		subscriber.setKycCompleted(request.isKycCompleted());
		subscriber.setNationalId(request.getNationalId());
		Subscriber savedSubscriber = subscriberRepo.save(subscriber);

		Activation activation = new Activation();
		activation.setSubscriber(savedSubscriber);
		activation.setStatus(ActivationStatus.PENDING);

		Activation savedActivation = activationRepo.save(activation);

		CreateSubscriberResponse response = new CreateSubscriberResponse();
		response.setSubscriberId(savedSubscriber.getId());
		response.setActivationId(savedActivation.getId());
		response.setStatus(savedActivation.getStatus().name());

		return response;

	}

	    @Transactional
	    public ActivationStatusResponse activateSubscriber(Long subscriberId, ActivateSubscriberRequest request) {
	        Subscriber subscriber = subscriberRepo.findById(subscriberId)
	                .orElseThrow(() -> new IllegalArgumentException("Subscriber not found"));

	        if (!subscriber.isKycCompleted()) {
	            throw new IllegalStateException("KYC not completed");
	        }

	        Activation activation = new Activation();
	        activation.setSubscriber(subscriber);
	        activation.setActivationChannel(request.getActivationChannel());
	        activation.setStatus(ActivationStatus.IN_PROGRESS);

	        // For now, we directly mark as ACTIVE (later you can simulate external calls)
	        activation.setStatus(ActivationStatus.ACTIVE);

	        Activation savedActivation = activationRepo.save(activation);

	        ActivationStatusResponse response = new ActivationStatusResponse();
	        response.setActivationId(savedActivation.getId());
	        response.setSubscriberId(subscriber.getId());
	        response.setStatus(savedActivation.getStatus().name());
	        response.setFailureReason(savedActivation.getFailureReason());
	        return response;
	    }

	    @Transactional(readOnly = true)
	    public ActivationStatusResponse getActivationStatus(Long activationId) {
	        Activation activation = activationRepo.findById(activationId)
	                .orElseThrow(() -> new IllegalArgumentException("Activation not found"));

	        ActivationStatusResponse response = new ActivationStatusResponse();
	        response.setActivationId(activation.getId());
	        response.setSubscriberId(activation.getSubscriber().getId());
	        response.setStatus(activation.getStatus().name());
	        response.setFailureReason(activation.getFailureReason());
	        return response;
	    }
	}



