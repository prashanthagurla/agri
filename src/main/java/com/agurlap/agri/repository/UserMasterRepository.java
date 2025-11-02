package com.agurlap.agri.repository;

import com.agurlap.agri.model.UserMasterModel;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface UserMasterRepository extends JpaRepository<UserMasterModel, String> {


    Optional<UserMasterModel> findByContact(String contact);
}
