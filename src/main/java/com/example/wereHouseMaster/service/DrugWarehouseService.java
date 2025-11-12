package com.example.wereHouseMaster.service;

import com.example.wereHouseMaster.entity.DrugWarehouse;
import com.example.wereHouseMaster.exceptionGlobal.ResourceNotFoundException;
import com.example.wereHouseMaster.model.ResponseDto;
import com.example.wereHouseMaster.model.StatusCode;
import com.example.wereHouseMaster.repository.DrugWarehouseRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class DrugWarehouseService implements DrugWarehouseServiceInterface {

    @Autowired
    private DrugWarehouseRepository drugWarehouseRepository;

    @Override
    public ResponseDto saveDrugWarehouse(DrugWarehouse drugWarehouse) {
        DrugWarehouse saved = drugWarehouseRepository.save(drugWarehouse);
        return new ResponseDto("Success", StatusCode.CREATED, saved);
    }

    @Override
    public ResponseDto getAllDrugWarehouses() {
        List<DrugWarehouse> list = drugWarehouseRepository.findAll();
        return new ResponseDto("Success", StatusCode.SUCCESS, list);
    }

    @Override
    public ResponseDto getDrugWarehouseById(Long id) {
        DrugWarehouse warehouse = drugWarehouseRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("DrugWarehouse not found with id: " + id));
        return new ResponseDto("Success", StatusCode.SUCCESS, warehouse);
    }

    @Override
    public ResponseDto updateDrugWarehouseByStoreName(String storeName, DrugWarehouse details) {
        DrugWarehouse warehouse = drugWarehouseRepository.findByStoreName(storeName)
                .orElseThrow(() -> new ResourceNotFoundException("DrugWarehouse not found with store name: " + storeName));

        warehouse.setDrugStoreType(details.getDrugStoreType());
        warehouse.setDistrict(details.getDistrict());
        warehouse.setLocation(details.getLocation());
        warehouse.setNoOfBeds(details.getNoOfBeds());
        warehouse.setDistanceInKm(details.getDistanceInKm());
        warehouse.setVirtualStore(details.getVirtualStore());
        warehouse.setDistrictStoreName(details.getDistrictStoreName());
        warehouse.setAreaType(details.getAreaType());
        warehouse.setMobileNo(details.getMobileNo());
        warehouse.setStoreCode(details.getStoreCode());
        warehouse.setOwnerType(details.getOwnerType());
        warehouse.setAssociatedEmployee(details.getAssociatedEmployee());
        warehouse.setTimeBound(details.getTimeBound());
        warehouse.setEffectiveFrom(details.getEffectiveFrom());
        warehouse.setRemarks(details.getRemarks());
        warehouse.setHeader1(details.getHeader1());
        warehouse.setHeader2(details.getHeader2());
        warehouse.setHeader3(details.getHeader3());
        warehouse.setDesignationName(details.getDesignationName());
        warehouse.setTelephoneNo(details.getTelephoneNo());
        warehouse.setEmail(details.getEmail());
        warehouse.setWebsite(details.getWebsite());
        warehouse.setFaxNo(details.getFaxNo());
        warehouse.setDesktopApplication(details.getDesktopApplication());
        warehouse.setDigitalSignature(details.getDigitalSignature());
        warehouse.setStockUpdation(details.getStockUpdation());
        warehouse.setNinNo(details.getNinNo());
        warehouse.setLatitude(details.getLatitude());
        warehouse.setLongitude(details.getLongitude());

        DrugWarehouse updated = drugWarehouseRepository.save(warehouse);
        return new ResponseDto("Success", StatusCode.SUCCESS, updated);
    }

    @Override
    public ResponseDto deleteDrugBaseStoreName(String storeName) {
        DrugWarehouse warehouse = drugWarehouseRepository.findByStoreName(storeName)
                .orElseThrow(() -> new ResourceNotFoundException("Warehouse not found with store name: " + storeName));
        drugWarehouseRepository.delete(warehouse);
        return new ResponseDto("Success", StatusCode.SUCCESS, null);
    }
}
