package com.utas.subscriber.controller;

import com.utas.subscriber.dto.*;
import com.utas.subscriber.service.SubscriberService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/subscribers")
public class SubscriberController {

	private final SubscriberService subscriberService;

	public SubscriberController(SubscriberService subscriberService) {
		this.subscriberService = subscriberService;
	}

	@PostMapping
	public ResponseEntity<CreateSubscriberResponse> createSubscriber(@RequestBody CreateSubscriberRequest request) {
		return ResponseEntity.ok(subscriberService.createSubscriber(request));
	}

	@PostMapping("/{subscriberId}/activate")
	public ResponseEntity<ActivationStatusResponse> activateSubscriber(@PathVariable Long subscriberId,
			@RequestBody ActivateSubscriberRequest request) {
		return ResponseEntity.ok(subscriberService.activateSubscriber(subscriberId, request));
	}

	@GetMapping("/activations/{activationId}")
	public ResponseEntity<ActivationStatusResponse> getActivationStatus(@PathVariable Long activationId) {
		return ResponseEntity.ok(subscriberService.getActivationStatus(activationId));
	}
}
