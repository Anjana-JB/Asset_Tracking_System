
package com.demo.asset.tracking.system.Service;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.demo.asset.tracking.system.Entity.Asset;
import com.demo.asset.tracking.system.Repository.AssetRepository;

@Service
public class AssetService {

	@Autowired
    private AssetRepository assetRepo;

/////////////////////////////  CREATE  ////////////////////////////////////

public Asset createAsset(Asset asset) {
asset.setIsDeleted(false);
System.out.println("Saved successfully");
        return assetRepo.save(asset);
    }

/////////////////////////  VIEW ALL ASSETS/////////////////////////////////

public List<Asset> getAllAssets() {
        return assetRepo.findByIsDeletedFalse();
    }

///////////////////////  VIEW ASSET BY ID ONLY   /////////////////////////

public Optional<Asset> getAssetById(Integer id) {
        return assetRepo.findByIdAndIsDeletedFalse(id);
    }

//////////////////////////   UPDATE ASSET   ///////////////////////////////

public Asset updateAsset(Integer id, Asset updateAsset) {

        Asset asset = assetRepo.findById(id).orElseThrow();

        if (updateAsset.getName() != null)
            asset.setName(updateAsset.getName());

        if (updateAsset.getType() != null)
            asset.setType(updateAsset.getType());

        if (updateAsset.getStatus() != null)
            asset.setStatus(updateAsset.getStatus());

        return assetRepo.save(asset);
    }

///////////////////////////  SOFT DELETE  ///////////////////////////

public void softDelete(Integer id) {

        Asset asset = assetRepo.findById(id).orElseThrow();
        asset.setIsDeleted(true);
        assetRepo.save(asset);
    }

}
