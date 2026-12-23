package com.rays.ctl;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.rays.common.BaseCtl;
import com.rays.dto.HotelDTO;
import com.rays.form.HotelForm;
import com.rays.service.HotelServiceInt;

/**
 * REST controller for managing Hotel-related operations in the ORS application.
 * <p>
 * Extends {@link BaseCtl} to inherit common CRUD and search endpoints,
 * parameterized with {@link HotelDTO}, {@link HotelServiceInt}, and {@link HotelForm}.
 * All endpoints are accessible under the {@code /Hotel} base URL mapping.
 * </p>
 *
 * @author Sejal
 */
@RestController
@RequestMapping(value = "Hotel")
public class HotelCtl extends BaseCtl<HotelDTO, HotelServiceInt, HotelForm> {

}