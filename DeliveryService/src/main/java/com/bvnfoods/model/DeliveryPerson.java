package com.bvnfoods.model;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "delivery_persons")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class DeliveryPerson {
	
	private long deliveryPersonId;
	
	private String deliveryPersonName;
	
	private String aadharNum;
	
	private String phoneNum;
	
	private String email;
	
	private boolean isAvailable;
	
	@OneToMany(cascade = CascadeType.ALL,mappedBy = "deliveryPerson")
	private List<DeliveryAssignment> deliveryAssignments;
	
	
	

}
