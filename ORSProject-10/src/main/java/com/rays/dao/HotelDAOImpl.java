package com.rays.dao;

import java.util.ArrayList;
import java.util.List;

import javax.persistence.criteria.CriteriaBuilder;
import javax.persistence.criteria.Predicate;
import javax.persistence.criteria.Root;

import org.springframework.stereotype.Repository;

import com.rays.common.BaseDAOImpl;
import com.rays.dto.HotelDTO;

/**
 * Data Access Object (DAO) implementation for {@link HotelDTO} in the ORS application.
 * <p>
 * Extends {@link BaseDAOImpl} to inherit common JPA-based CRUD operations and
 * implements {@link HotelDAOInt}. Provides the DTO class type and builds dynamic
 * search filter predicates based on hotel attributes.
 * </p>
 *
 * @author Sejal
 */
@Repository
public class HotelDAOImpl extends BaseDAOImpl<HotelDTO> implements HotelDAOInt {

    /**
     * Returns the {@link Class} type of {@link HotelDTO} managed by this DAO.
     *
     * @return {@code HotelDTO.class}
     */
    @Override
    public Class<HotelDTO> getDTOClass() {
        return HotelDTO.class;
    }

    /**
     * Builds and returns a list of JPA {@link Predicate} conditions for filtering
     * hotel records based on the non-empty or non-null fields of the given {@link HotelDTO}.
     * <ul>
     *   <li>{@code hotelName} - starts-with match</li>
     *   <li>{@code city} - starts-with match</li>
     *   <li>{@code roomType} - exact match</li>
     *   <li>{@code contactNumber} - starts-with match</li>
     *   <li>{@code status} - exact match</li>
     * </ul>
     *
     * @param dto             the {@link HotelDTO} containing filter values
     * @param criteriaBuilder the {@link CriteriaBuilder} used to construct predicates
     * @param qRoot           the {@link Root} of the criteria query for {@link HotelDTO}
     * @return a list of {@link Predicate} conditions for the WHERE clause
     */
    @Override
    public List<Predicate> getWhereClause(HotelDTO dto, CriteriaBuilder criteriaBuilder, Root<HotelDTO> qRoot) {

        List<Predicate> conditions = new ArrayList<Predicate>();

        if (!isEmptyString(dto.getHotelName())) {
            conditions.add(criteriaBuilder.like(qRoot.get("hotelName"), dto.getHotelName() + "%"));
        }
        if (!isEmptyString(dto.getCity())) {
            conditions.add(criteriaBuilder.like(qRoot.get("city"), dto.getCity() + "%"));
        }
        if (!isEmptyString(dto.getRoomType())) {
            conditions.add(criteriaBuilder.equal(qRoot.get("roomType"), dto.getRoomType()));
        }
        if (!isEmptyString(dto.getContactNumber())) {
            conditions.add(criteriaBuilder.like(qRoot.get("contactNumber"), dto.getContactNumber() + "%"));
        }
        if (!isEmptyString(dto.getStatus())) {
            conditions.add(criteriaBuilder.equal(qRoot.get("status"), dto.getStatus()));
        }
        return conditions;
    }
}