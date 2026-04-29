package com.ddugky.residentialFacility.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.ddugky.residentialFacility.requestEntity.FifthToiletsDetialsEntity;


@Repository
public interface FifthToiletsDetailsRepository extends JpaRepository<FifthToiletsDetialsEntity, Integer> {

}
