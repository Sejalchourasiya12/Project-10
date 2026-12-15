package com.rays.dto;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Table;

import com.rays.common.BaseDTO;

/**
 * Data Transfer Object (DTO) representing a Hotel entity in the ORS application.
 * <p>
 * Maps to the {@code ST_HOTEL} database table and holds hotel-related
 * information such as name, city, room type, price per night, contact number
 * and status.
 * </p>
 *
 * @author Sejal
 */
@Entity
@Table(name = "ST_HOTEL")
public class HotelDTO extends BaseDTO {

    /**
     * The name of the hotel.
     */
    @Column(name = "HOTEL_NAME", length = 50)
    private String hotelName;

    /**
     * The city in which the hotel is located.
     */
    @Column(name = "CITY", length = 50)
    private String city;

    /**
     * The type of room offered (e.g., "Deluxe", "Suite").
     */
    @Column(name = "ROOM_TYPE", length = 50)
    private String roomType;

    /**
     * The price per night for the room.
     */
    @Column(name = "PRICE_PER_NIGHT")
    private Double pricePerNight;

    /**
     * The contact phone number of the hotel.
     */
    @Column(name = "CONTACT_NUMBER", length = 50)
    private String contactNumber;

    /**
     * The status of the hotel (e.g., "Active", "Inactive").
     */
    @Column(name = "STATUS", length = 50)
    private String status;

    /**
     * Returns the name of the hotel.
     *
     * @return the hotel name as a {@link String}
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
     * Returns the city in which the hotel is located.
     *
     * @return the city as a {@link String}
     */
    public String getCity() {
        return city;
    }

    /**
     * Sets the city in which the hotel is located.
     *
     * @param city the city to set
     */
    public void setCity(String city) {
        this.city = city;
    }

    /**
     * Returns the type of room offered.
     *
     * @return the room type as a {@link String}
     */
    public String getRoomType() {
        return roomType;
    }

    /**
     * Sets the type of room offered.
     *
     * @param roomType the room type to set
     */
    public void setRoomType(String roomType) {
        this.roomType = roomType;
    }

    /**
     * Returns the price per night for the room.
     *
     * @return the price per night as a {@link Double}
     */
    public Double getPricePerNight() {
        return pricePerNight;
    }

    /**
     * Sets the price per night for the room.
     *
     * @param pricePerNight the price per night to set
     */
    public void setPricePerNight(Double pricePerNight) {
        this.pricePerNight = pricePerNight;
    }

    /**
     * Returns the contact phone number of the hotel.
     *
     * @return the contact number as a {@link String}
     */
    public String getContactNumber() {
        return contactNumber;
    }

    /**
     * Sets the contact phone number of the hotel.
     *
     * @param contactNumber the contact number to set
     */
    public void setContactNumber(String contactNumber) {
        this.contactNumber = contactNumber;
    }

    /**
     * Returns the status of the hotel.
     *
     * @return the status as a {@link String}
     */
    public String getStatus() {
        return status;
    }

    /**
     * Sets the status of the hotel.
     *
     * @param status the status to set
     */
    public void setStatus(String status) {
        this.status = status;
    }

    /**
     * Returns the display value for dropdown list usage.
     *
     * @return the hotel name as a {@link String}
     */
    @Override
    public String getValue() {
        return hotelName;
    }

    /**
     * Returns the unique key attribute name used for duplicate checking.
     *
     * @return {@code "hotelName"} as the unique key attribute
     */
    @Override
    public String getUniqueKey() {
        return "hotelName";
    }

    /**
     * Returns the value of the unique key attribute for this entity instance.
     *
     * @return the hotel name as the unique key value
     */
    @Override
    public String getUniqueValue() {
        return hotelName;
    }

    /**
     * Returns the human-readable label for this entity.
     *
     * @return {@code "Hotel Name"} as the display label
     */
    @Override
    public String getLabel() {
        return "Hotel Name";
    }

    /**
     * Returns the logical table name associated with this entity.
     *
     * @return {@code "Hotel"} as the table name
     */
    @Override
    public String getTableName() {
        return "Hotel";
    }
}