package com.agurlap.agri.repository;

import com.agurlap.agri.model.AddressModel;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AddressRepository extends JpaRepository<AddressModel,String> {
}
