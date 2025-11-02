package com.agurlap.agri.repository;

import com.agurlap.agri.model.MasterFarmerModel;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface MasterFarmerRepository extends JpaRepository<MasterFarmerModel,String> {
}
