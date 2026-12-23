package com.rays.form;

import javax.validation.constraints.NotEmpty;

import com.rays.common.BaseForm;
import com.rays.dto.DroneDeliveryDTO;

/**
 * Form class for handling drone delivery operations.
 * This class captures drone code, operator name, delivery zone
 * and delivery status.
 * Extends BaseForm with DroneDeliveryDTO as the DTO type.
 */
public class DroneDeliveryForm extends BaseForm<DroneDeliveryDTO> {

	@NotEmpty(message = "Drone Code is Required")
	private String droneCode;

	@NotEmpty(message = "Operator Name is Required")
	private String operatorName;

	@NotEmpty(message = "Delivery Zone is Required")
	private String deliveryZone;

	@NotEmpty(message = "Delivery Status is Required")
	private String deliveryStatus;

	public String getDroneCode() {
		return droneCode;
	}

	public void setDroneCode(String droneCode) {
		this.droneCode = droneCode;
	}

	public String getOperatorName() {
		return operatorName;
	}

	public void setOperatorName(String operatorName) {
		this.operatorName = operatorName;
	}

	public String getDeliveryZone() {
		return deliveryZone;
	}

	public void setDeliveryZone(String deliveryZone) {
		this.deliveryZone = deliveryZone;
	}

	public String getDeliveryStatus() {
		return deliveryStatus;
	}

	public void setDeliveryStatus(String deliveryStatus) {
		this.deliveryStatus = deliveryStatus;
	}

	@Override
	public DroneDeliveryDTO getDto() {
		DroneDeliveryDTO dto = initDTO(new DroneDeliveryDTO());
		dto.setDroneCode(droneCode);
		dto.setOperatorName(operatorName);
		dto.setDeliveryZone(deliveryZone);
		dto.setDeliveryStatus(deliveryStatus);
		return dto;
	}
}