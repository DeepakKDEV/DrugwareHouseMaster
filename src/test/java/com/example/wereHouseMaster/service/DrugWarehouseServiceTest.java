package com.example.wereHouseMaster.service;

import com.example.wereHouseMaster.entity.DrugWarehouse;
import com.example.wereHouseMaster.enums.DrugStoreType;
import com.example.wereHouseMaster.exceptionGlobal.ResourceNotFoundException;
import com.example.wereHouseMaster.model.ResponseDto;
import com.example.wereHouseMaster.model.StatusCode;
import com.example.wereHouseMaster.repository.DrugWarehouseRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import java.time.LocalDate;
import java.util.Arrays;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class DrugWarehouseServiceTest {

    @Mock
    private DrugWarehouseRepository drugWarehouseRepository;

    @InjectMocks
    private DrugWarehouseService drugWarehouseService;

    private DrugWarehouse warehouse;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);

        warehouse = new DrugWarehouse();
        warehouse.setId(1L);
        warehouse.setStoreName("BiharStore");
        warehouse.setDrugStoreType(DrugStoreType.ADHO);
        warehouse.setDistrict("Patna");
        warehouse.setLocation("Sector 59");
        warehouse.setNoOfBeds(50);
        warehouse.setDistanceInKm(10.5);
        warehouse.setVirtualStore(true);
        warehouse.setEffectiveFrom(LocalDate.now());
    }

    @Test
    void testSaveDrugWarehouse() {
        when(drugWarehouseRepository.save(any(DrugWarehouse.class))).thenReturn(warehouse);

        ResponseDto response = drugWarehouseService.saveDrugWarehouse(warehouse);

        assertEquals("Success", response.getStatus());
        assertEquals(StatusCode.CREATED, response.getStatusCode());
        assertNotNull(response.getData());
        verify(drugWarehouseRepository, times(1)).save(warehouse);
    }

    @Test
    void testGetAllDrugWarehouses() {
        when(drugWarehouseRepository.findAll()).thenReturn(Arrays.asList(warehouse));

        ResponseDto response = drugWarehouseService.getAllDrugWarehouses();

        assertEquals("Success", response.getStatus());
        assertEquals(StatusCode.SUCCESS, response.getStatusCode());
        assertTrue(((List<?>) response.getData()).size() > 0);
        verify(drugWarehouseRepository, times(1)).findAll();
    }

    @Test
    void testGetDrugWarehouseById() {
        when(drugWarehouseRepository.findById(1L)).thenReturn(Optional.of(warehouse));

        ResponseDto response = drugWarehouseService.getDrugWarehouseById(1L);

        assertEquals("Success", response.getStatus());
        assertEquals(StatusCode.SUCCESS, response.getStatusCode());
        assertNotNull(response.getData());
        verify(drugWarehouseRepository, times(1)).findById(1L);
    }

    @Test
    void testGetDrugWarehouseById_NotFound() {
        when(drugWarehouseRepository.findById(1L)).thenReturn(Optional.empty());
        assertThrows(ResourceNotFoundException.class, () -> drugWarehouseService.getDrugWarehouseById(1L));
    }

    @Test
    void testUpdateDrugWarehouseByStoreName() {
        when(drugWarehouseRepository.findByStoreName("BiharStore")).thenReturn(Optional.of(warehouse));
        when(drugWarehouseRepository.save(any(DrugWarehouse.class))).thenReturn(warehouse);

        warehouse.setDistrict("Nalanda");
        ResponseDto response = drugWarehouseService.updateDrugWarehouseByStoreName("BiharStore", warehouse);

        assertEquals("Success", response.getStatus());
        assertEquals(StatusCode.SUCCESS, response.getStatusCode());
        verify(drugWarehouseRepository, times(1)).save(warehouse);
    }

    @Test
    void testUpdateDrugWarehouseByStoreName_NotFound() {
        when(drugWarehouseRepository.findByStoreName("Unknown")).thenReturn(Optional.empty());
        assertThrows(ResourceNotFoundException.class, () ->
                drugWarehouseService.updateDrugWarehouseByStoreName("Unknown", warehouse));
    }

    @Test
    void testDeleteDrugWarehouseByStoreName() {
        when(drugWarehouseRepository.findByStoreName("BiharStore")).thenReturn(Optional.of(warehouse));

        ResponseDto response = drugWarehouseService.deleteDrugBaseStoreName("BiharStore");

        assertEquals("Success", response.getStatus());
        assertEquals(StatusCode.SUCCESS, response.getStatusCode());
        verify(drugWarehouseRepository, times(1)).delete(warehouse);
    }

    @Test
    void testDeleteDrugWarehouseByStoreName_NotFound() {
        when(drugWarehouseRepository.findByStoreName("Invalid")).thenReturn(Optional.empty());
        assertThrows(ResourceNotFoundException.class, () ->
                drugWarehouseService.deleteDrugBaseStoreName("Invalid"));
    }
}
