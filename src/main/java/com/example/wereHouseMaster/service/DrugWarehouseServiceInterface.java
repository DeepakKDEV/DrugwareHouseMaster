package com.example.wereHouseMaster.service;

import com.example.wereHouseMaster.entity.DrugWarehouse;
import com.example.wereHouseMaster.model.ResponseDto;

public interface DrugWarehouseServiceInterface {
    ResponseDto saveDrugWarehouse(DrugWarehouse drugWarehouse);
    ResponseDto getAllDrugWarehouses();
    ResponseDto getDrugWarehouseById(Long id);

    ResponseDto updateDrugWarehouseByStoreName(String storeName, DrugWarehouse drugWarehouseDetails);

    ResponseDto deleteDrugBaseStoreName(String storeName);
}
