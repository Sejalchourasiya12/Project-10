package com.rays.form;

import javax.validation.constraints.DecimalMin;
import javax.validation.constraints.NotEmpty;
import javax.validation.constraints.NotNull;
import javax.validation.constraints.Pattern;

import com.rays.common.BaseForm;
import com.rays.dto.HotelDTO;

/**
 * Form class for handling hotel operations.
 * This class captures hotel details including name, city, room type,
 * price per night, contact number, and status.
 * Extends BaseForm with HotelDTO as the DTO type.
 *
 * @author Sejal
 */
public class HotelForm extends BaseForm<HotelDTO> {

	@NotEmpty(message = "Hotel Name is Required")
	private String hotelName;

	@NotEmpty(message = "City is Required")
	private String city;

	@NotEmpty(message = "Room Type is Required")
	private String roomType;

	@NotNull(message = "Price Per Night is Required")
	@DecimalMin(value = "1.0", message = "Price Per Night must be greater than 0")
	private Double pricePerNight;

	@NotEmpty(message = "Contact Number is Required")
	@Pattern(regexp = "(^$|[0-9]{10})", message = "Contact Number must be 10 digits")
	private String contactNumber;

	@NotEmpty(message = "Status is Required")
	private String status;

	/**
	 * Gets the name of the hotel.
	 *
	 * @return the hotel name
	 */
	public String getHotelName() {
		return hotelName;
	}

	/**
	 * Sets the name of the hotel.
	 *
	 * @param hotelName the hotel name to set
	 */
	public void setHotelName(String hotelName) {
		this.hotelName = hotelName;
	}

	/**
	 * Gets the city of the hotel.
	 *
	 * @return the city
	 */
	public String getCity() {
		return city;
	}

	/**
	 * Sets the city of the hotel.
	 *
	 * @param city the city to set
	 */
	public void setCity(String city) {
		this.city = city;
	}

	/**
	 * Gets the room type.
	 *
	 * @return the room type
	 */
	public String getRoomType() {
		return roomType;
	}

	/**
	 * Sets the room type.
	 *
	 * @param roomType the room type to set
	 */
	public void setRoomType(String roomType) {
		this.roomType = roomType;
	}

	/**
	 * Gets the price per night.
	 *
	 * @return the price per night
	 */
	public Double getPricePerNight() {
		return pricePerNight;
	}

	/**
	 * Sets the price per night.
	 *
	 * @param pricePerNight the price per night to set
	 */
	public void setPricePerNight(Double pricePerNight) {
		this.pricePerNight = pricePerNight;
	}

	/**
	 * Gets the contact number of the hotel.
	 *
	 * @return the contact number (must be a 10-digit number)
	 */
	public String getContactNumber() {
		return contactNumber;
	}

	/**
	 * Sets the contact number of the hotel.
	 *
	 * @param contactNumber the contact number to set (must be a 10-digit number)
	 */
	public void setContactNumber(String contactNumber) {
		this.contactNumber = contactNumber;
	}

	/**
	 * Gets the status of the hotel (e.g., Active, Inactive).
	 *
	 * @return the hotel status
	 */
	public String getStatus() {
		return status;
	}

	/**
	 * Sets the status of the hotel.
	 *
	 * @param status the hotel status to set
	 */
	public void setStatus(String status) {
		this.status = status;
	}

	/**
	 * Converts this form object to a HotelDTO object.
	 * Initializes a new DTO, populates it with all hotel details,
	 * and returns the populated DTO.
	 *
	 * @return the populated HotelDTO object
	 */
	@Override
	public HotelDTO getDto() {
		HotelDTO dto = initDTO(new HotelDTO());
		dto.setHotelName(hotelName);
		dto.setCity(city);
		dto.setRoomType(roomType);
		dto.setPricePerNight(pricePerNight);
		dto.setContactNumber(contactNumber);
		dto.setStatus(status);
		return dto;
	}

}