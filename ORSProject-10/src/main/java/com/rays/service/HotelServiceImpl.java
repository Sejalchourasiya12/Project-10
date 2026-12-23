package com.rays.service;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.rays.common.BaseServiceImpl;
import com.rays.dao.HotelDAOInt;
import com.rays.dto.HotelDTO;

/**
 * Service implementation for managing hotel operations.
 * Extends {@link BaseServiceImpl} to inherit common CRUD business logic
 * and implements {@link HotelServiceInt}.
 *
 * @author Sejal
 */
@Service
@Transactional
public class HotelServiceImpl extends BaseServiceImpl<HotelDTO, HotelDAOInt> implements HotelServiceInt {

}