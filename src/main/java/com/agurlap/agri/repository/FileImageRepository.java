package com.agurlap.agri.repository;

import com.agurlap.agri.model.FileImageModel;
import org.springframework.data.jpa.repository.JpaRepository;

public interface FileImageRepository extends JpaRepository<FileImageModel,String> {
}
