package com.bvnfoods.model;

import java.time.LocalTime;

import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;

public class DeliveryAssignment {
	
	
	private long deliveryAssignmentId;
	
	private String status;
	
	private LocalTime assignedTime;
	
	private long orderId;
	
	@ManyToOne
	@JoinColumn(name="delivery_person_id", nullable = false)
	private DeliveryPerson deliveryPerson;

}
