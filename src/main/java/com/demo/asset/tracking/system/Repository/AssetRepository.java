package com.demo.asset.tracking.system.Repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.demo.asset.tracking.system.Entity.Asset;

@Repository
public interface AssetRepository extends JpaRepository< Asset, Integer >{

List<Asset> findByIsDeletedFalse();

    Optional<Asset> findByIdAndIsDeletedFalse(Integer id);
}