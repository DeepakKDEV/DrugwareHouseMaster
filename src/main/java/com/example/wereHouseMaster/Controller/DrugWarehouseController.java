package com.example.wereHouseMaster.Controller;

import com.example.wereHouseMaster.entity.DrugWarehouse;
import com.example.wereHouseMaster.model.ResponseDto;
import com.example.wereHouseMaster.model.StatusCode;
import com.example.wereHouseMaster.model.StatusMessage;
import com.example.wereHouseMaster.service.DrugWarehouseServiceInterface;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/drug-warehouse")
public class DrugWarehouseController {

    @Autowired
    private DrugWarehouseServiceInterface drugWarehouseService;


    @Operation(summary = "Save Drug Warehouse", description = "Save a new drug warehouse record into the database.")
    @ApiResponses({
            @ApiResponse(responseCode = "201", description = "Drug warehouse saved successfully"),
            @ApiResponse(responseCode = "400", description = "Invalid request data")
    })
    @PostMapping("/save")
    public ResponseEntity<ResponseDto> saveDrugWarehouse(@RequestBody DrugWarehouse drugWarehouse) {
        ResponseDto response = drugWarehouseService.saveDrugWarehouse(drugWarehouse);
        response.setStatus("Success");
        response.setStatusCode(StatusCode.CREATED);
        response.setMessage(StatusMessage.SAVE_SUCCESS);
        return new ResponseEntity<>(response, HttpStatus.CREATED);
    }

    @Operation(summary = "Get All Drug Warehouses", description = "Fetch all drug warehouse records from the database.")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Successfully retrieved all drug warehouses"),
            @ApiResponse(responseCode = "404", description = "No warehouses found")
    })
    @GetMapping("/getAll")
    public ResponseEntity<ResponseDto> getAllDrugWarehouses() {
        ResponseDto response = drugWarehouseService.getAllDrugWarehouses();
        response.setStatus("Success");
        response.setStatusCode(StatusCode.SUCCESS);
        response.setMessage(StatusMessage.FETCH_SUCCESS);
        return new ResponseEntity<>(response, HttpStatus.OK);
    }

    @Operation(summary = "Get Drug Warehouse By ID", description = "Fetch a single drug warehouse by its ID.")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Successfully retrieved drug warehouse"),
            @ApiResponse(responseCode = "404", description = "Drug warehouse not found")
    })
    @GetMapping("/get/{id}")
    public ResponseEntity<ResponseDto> getDrugWarehouseById(@PathVariable Long id) {
        ResponseDto response = drugWarehouseService.getDrugWarehouseById(id);
        response.setStatus("Success");
        response.setStatusCode(StatusCode.SUCCESS);
        response.setMessage(StatusMessage.FETCH_SUCCESS);
        return new ResponseEntity<>(response, HttpStatus.OK);
    }

    @Operation(summary = "Update Drug Warehouse", description = "Update a drug warehouse using the store name as a reference.")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Drug warehouse updated successfully"),
            @ApiResponse(responseCode = "404", description = "Drug warehouse not found")
    })
    @PutMapping("/modify/{storeName}")
    public ResponseEntity<ResponseDto> updateDrugWarehouseByStoreName(
            @PathVariable String storeName,
            @RequestBody DrugWarehouse drugWarehouseDetails) {
        ResponseDto response = drugWarehouseService.updateDrugWarehouseByStoreName(storeName, drugWarehouseDetails);
        response.setStatus("Success");
        response.setStatusCode(StatusCode.SUCCESS);
        response.setMessage(StatusMessage.UPDATE_SUCCESS);
        return new ResponseEntity<>(response, HttpStatus.OK);
    }

    @Operation(summary = "Delete Drug Warehouse", description = "Delete a drug warehouse by its store name.")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Drug warehouse deleted successfully"),
            @ApiResponse(responseCode = "404", description = "Drug warehouse not found")
    })
    @DeleteMapping("/delete/{storeName}")
    public ResponseEntity<ResponseDto> deleteDrugBaseStoreName(@PathVariable String storeName) {
        ResponseDto response = drugWarehouseService.deleteDrugBaseStoreName(storeName);
        response.setStatus("Success");
        response.setStatusCode(StatusCode.SUCCESS);
        response.setMessage(StatusMessage.DELETE_SUCCESS);
        return new ResponseEntity<>(response, HttpStatus.OK);
    }
}
