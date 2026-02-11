package com.utas.subscriber.dto;

public class ActivationStatusResponse {
	
	private Long activationId;
	private Long subscriberId;
	private String status;
	private String failureReason;
	
	
	public Long getActivationId() {
		return activationId;
	}
	public void setActivationId(Long activationId) {
		this.activationId = activationId;
	}
	public Long getSubscriberId() {
		return subscriberId;
	}
	public void setSubscriberId(Long subscriberId) {
		this.subscriberId = subscriberId;
	}
	public String getStatus() {
		return status;
	}
	public void setStatus(String status) {
		this.status = status;
	}
	public String getFailureReason() {
		return failureReason;
	}
	public void setFailureReason(String failureReason) {
		this.failureReason = failureReason;
	}
	public ActivationStatusResponse() {
		super();
		
	}
	
	
	
	

}
