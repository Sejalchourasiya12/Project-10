package com.rays.dao;

import java.util.ArrayList;
import java.util.List;

import javax.persistence.criteria.CriteriaBuilder;
import javax.persistence.criteria.Predicate;
import javax.persistence.criteria.Root;

import org.springframework.stereotype.Repository;

import com.rays.common.BaseDAOImpl;
import com.rays.dto.DroneDeliveryDTO;

/**
 * DAO implementation for DroneDeliveryDTO.
 */
@Repository
public class DroneDeliveryDAOImpl extends BaseDAOImpl<DroneDeliveryDTO> implements DroneDeliveryDAOInt {

    @Override
    public Class<DroneDeliveryDTO> getDTOClass() {
        return DroneDeliveryDTO.class;
    }

    @Override
    public List<Predicate> getWhereClause(DroneDeliveryDTO dto, CriteriaBuilder criteriaBuilder,
            Root<DroneDeliveryDTO> qRoot) {

        List<Predicate> conditions = new ArrayList<Predicate>();

        if (!isEmptyString(dto.getDroneCode())) {
            conditions.add(criteriaBuilder.like(qRoot.get("droneCode"), dto.getDroneCode() + "%"));
        }
        if (!isEmptyString(dto.getOperatorName())) {
            conditions.add(criteriaBuilder.like(qRoot.get("operatorName"), dto.getOperatorName() + "%"));
        }
        if (!isEmptyString(dto.getDeliveryZone())) {
            conditions.add(criteriaBuilder.like(qRoot.get("deliveryZone"), dto.getDeliveryZone() + "%"));
        }
        if (!isEmptyString(dto.getDeliveryStatus())) {
            conditions.add(criteriaBuilder.equal(qRoot.get("deliveryStatus"), dto.getDeliveryStatus()));
        }
        return conditions;
    }
}