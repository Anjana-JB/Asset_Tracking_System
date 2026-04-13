package com.demo.asset.tracking.system.Controller;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.demo.asset.tracking.system.Entity.Asset;
import com.demo.asset.tracking.system.Service.AssetService;

@RestController
@RequestMapping("/assets")
public class AssetController {
	

		@Autowired
		    private AssetService assetService;

		/////////////  CREATE  /////////////////////////
		@PostMapping
		    public Asset create(@RequestBody Asset asset) {
		        return assetService.createAsset(asset);
		    }

		/////////////  VIEW ALL  /////////////////////////
		@GetMapping
		    public List<Asset> getAll() {
		        return assetService.getAllAssets();
		    }

		/////////////  VIEW BY ID  /////////////////////////
		    @GetMapping("/{id}")
		    public Asset getById(@PathVariable Integer id) {
		        return assetService.getAssetById(id).orElse(null);
		    }
		    /////////////  UPDATE  /////////////////////////
		    @PatchMapping("/{id}")
		    public Asset update(@PathVariable Integer id, @RequestBody Asset asset) {
		        return assetService.updateAsset(id, asset);
		    }

		    /////////////  SOFT DELETE  /////////////////////////
		    @DeleteMapping("/{id}")
		    public String delete(@PathVariable Integer id) {
		    assetService.softDelete(id);
		        return "Deleted successfully";
		    }
	}
