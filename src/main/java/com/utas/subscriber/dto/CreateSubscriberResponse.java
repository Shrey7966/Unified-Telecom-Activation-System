package com.utas.subscriber.dto;

public class CreateSubscriberResponse {
	
	private Long subscriberId;
	private Long activationId;
	private String status;
	public Long getSubscriberId() {
		return subscriberId;
	}
	public void setSubscriberId(Long subscriberId) {
		this.subscriberId = subscriberId;
	}
	public Long getActivationId() {
		return activationId;
	}
	public void setActivationId(Long activationId) {
		this.activationId = activationId;
	}
	public String getStatus() {
		return status;
	}
	public void setStatus(String status) {
		this.status = status;
	}

	public CreateSubscriberResponse() {
		super();
	}
	
	
	
	

}
