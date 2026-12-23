package com.rays.dto;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Table;

import com.rays.common.BaseDTO;

/**
 * DTO representing a Drone Delivery entity.
 * Maps to the ST_DRONE_DELIVERY table.
 */
@Entity
@Table(name = "ST_DRONE_DELIVERY")
public class DroneDeliveryDTO extends BaseDTO {

    @Column(name = "DRONE_CODE", length = 50)
    private String droneCode;

    @Column(name = "OPERATOR_NAME", length = 50)
    private String operatorName;

    @Column(name = "DELIVERY_ZONE", length = 50)
    private String deliveryZone;

    @Column(name = "DELIVERY_STATUS", length = 50)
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
    public String getValue() {
        return droneCode;
    }

    @Override
    public String getUniqueKey() {
        return "droneCode";
    }

    @Override
    public String getUniqueValue() {
        return droneCode;
    }

    @Override
    public String getLabel() {
        return "Drone Code";
    }

    @Override
    public String getTableName() {
        return "DroneDelivery";
    }
}