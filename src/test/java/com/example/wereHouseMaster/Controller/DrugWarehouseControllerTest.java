package com.example.wereHouseMaster.Controller;

import com.example.wereHouseMaster.entity.DrugWarehouse;
import com.example.wereHouseMaster.model.ResponseDto;
import com.example.wereHouseMaster.model.StatusCode;
import com.example.wereHouseMaster.model.StatusMessage;
import com.example.wereHouseMaster.service.DrugWarehouseServiceInterface;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

public class DrugWarehouseControllerTest {

    @Mock
    private DrugWarehouseServiceInterface drugWarehouseService;

    @InjectMocks
    private DrugWarehouseController drugWarehouseController;

    private DrugWarehouse drugWarehouse;
    private ResponseDto responseDto;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);

        drugWarehouse = new DrugWarehouse();
        drugWarehouse.setStoreName("Central Medical Store");

        responseDto = new ResponseDto("Success", "Initial message", drugWarehouse);
    }

    @Test
    void testSaveDrugWarehouse() {
        when(drugWarehouseService.saveDrugWarehouse(any(DrugWarehouse.class))).thenReturn(responseDto);

        ResponseEntity<ResponseDto> response = drugWarehouseController.saveDrugWarehouse(drugWarehouse);

        assertEquals(HttpStatus.CREATED, response.getStatusCode());
        assertEquals("Success", response.getBody().getStatus());
        assertEquals(StatusMessage.SAVE_SUCCESS, response.getBody().getMessage());
        assertEquals(StatusCode.CREATED, response.getBody().getStatusCode());
        verify(drugWarehouseService, times(1)).saveDrugWarehouse(any(DrugWarehouse.class));
    }

    @Test
    void testGetAllDrugWarehouses() {
        when(drugWarehouseService.getAllDrugWarehouses()).thenReturn(responseDto);

        ResponseEntity<ResponseDto> response = drugWarehouseController.getAllDrugWarehouses();

        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertEquals("Success", response.getBody().getStatus());
        assertEquals(StatusMessage.FETCH_SUCCESS, response.getBody().getMessage());
        assertEquals(StatusCode.SUCCESS, response.getBody().getStatusCode());
        verify(drugWarehouseService, times(1)).getAllDrugWarehouses();
    }

    @Test
    void testGetDrugWarehouseById() {
        when(drugWarehouseService.getDrugWarehouseById(1L)).thenReturn(responseDto);

        ResponseEntity<ResponseDto> response = drugWarehouseController.getDrugWarehouseById(1L);

        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertEquals("Success", response.getBody().getStatus());
        assertEquals(StatusMessage.FETCH_SUCCESS, response.getBody().getMessage());
        assertEquals(StatusCode.SUCCESS, response.getBody().getStatusCode());
        verify(drugWarehouseService, times(1)).getDrugWarehouseById(1L);
    }

    @Test
    void testUpdateDrugWarehouseByStoreName() {
        when(drugWarehouseService.updateDrugWarehouseByStoreName(eq("Central Medical Store"), any(DrugWarehouse.class)))
                .thenReturn(responseDto);

        ResponseEntity<ResponseDto> response = drugWarehouseController.updateDrugWarehouseByStoreName("Central Medical Store", drugWarehouse);

        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertEquals("Success", response.getBody().getStatus());
        assertEquals(StatusMessage.UPDATE_SUCCESS, response.getBody().getMessage());
        assertEquals(StatusCode.SUCCESS, response.getBody().getStatusCode());
        verify(drugWarehouseService, times(1))
                .updateDrugWarehouseByStoreName(eq("Central Medical Store"), any(DrugWarehouse.class));
    }

    @Test
    void testDeleteDrugBaseStoreName() {
        when(drugWarehouseService.deleteDrugBaseStoreName("Central Medical Store")).thenReturn(responseDto);

        ResponseEntity<ResponseDto> response = drugWarehouseController.deleteDrugBaseStoreName("Central Medical Store");

        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertEquals("Success", response.getBody().getStatus());
        assertEquals(StatusMessage.DELETE_SUCCESS, response.getBody().getMessage());
        assertEquals(StatusCode.SUCCESS, response.getBody().getStatusCode());
        verify(drugWarehouseService, times(1)).deleteDrugBaseStoreName("Central Medical Store");
    }
}
