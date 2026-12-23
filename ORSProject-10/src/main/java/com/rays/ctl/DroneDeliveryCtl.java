package com.rays.ctl;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.rays.common.BaseCtl;
import com.rays.dto.DroneDeliveryDTO;
import com.rays.form.DroneDeliveryForm;
import com.rays.service.DroneDeliveryServiceInt;

/**
 * REST controller for Drone Delivery operations.
 * All endpoints are accessible under the /DroneDelivery URL.
 */
@RestController
@RequestMapping(value = "DroneDelivery")
public class DroneDeliveryCtl extends BaseCtl<DroneDeliveryDTO, DroneDeliveryServiceInt, DroneDeliveryForm> {

}