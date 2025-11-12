package com.example.wereHouseMaster.entity;

import com.example.wereHouseMaster.enums.*;
import jakarta.persistence.*;
import java.time.LocalDate;

@Entity
@Table(name = "drug_warehouse")
public class DrugWarehouse {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String storeName;

    @Enumerated(EnumType.STRING)
    private DrugStoreType drugStoreType;

    private String district;
    private String location;

    private Integer noOfBeds;
    private Double distanceInKm;
    private Boolean VirtualStore;
    private String districtStoreName;

    @Enumerated(EnumType.STRING)
    private AreaType areaType;

    private String mobileNo;
    private String storeCode;

    @Enumerated(EnumType.STRING)
    private OwnerType ownerType;

    private String associatedEmployee;
    private Boolean TimeBound;
    private LocalDate effectiveFrom;
    private String remarks;

    // --- Report Headers ---
    private String header1;
    private String header2;
    private String header3;

    // --- Other Details ---
    private String designationName;
    private String telephoneNo;
    private String email;
    private String website;
    private String faxNo;

    @Enumerated(EnumType.STRING)
    private DesktopApplication desktopApplication;

    @Enumerated(EnumType.STRING)
    private DigitalSignature digitalSignature;

    @Enumerated(EnumType.STRING)
    private StockUpdation stockUpdation;

    private String ninNo;

    // --- Map Coordinates ---
    private Double latitude;
    private Double longitude;

    public DrugWarehouse(Long id, String storeName, DrugStoreType drugStoreType, String district, String location, Integer noOfBeds, Double distanceInKm, Boolean virtualStore, String districtStoreName, AreaType areaType, String mobileNo, String storeCode, OwnerType ownerType, String associatedEmployee, Boolean timeBound, LocalDate effectiveFrom, String remarks, String header1, String header2, String header3, String designationName, String telephoneNo, String email, String website, String faxNo, DesktopApplication desktopApplication, DigitalSignature digitalSignature, StockUpdation stockUpdation, String ninNo, Double latitude, Double longitude) {
        this.id = id;
        this.storeName = storeName;
        this.drugStoreType = drugStoreType;
        this.district = district;
        this.location = location;
        this.noOfBeds = noOfBeds;
        this.distanceInKm = distanceInKm;
        VirtualStore = virtualStore;
        this.districtStoreName = districtStoreName;
        this.areaType = areaType;
        this.mobileNo = mobileNo;
        this.storeCode = storeCode;
        this.ownerType = ownerType;
        this.associatedEmployee = associatedEmployee;
        TimeBound = timeBound;
        this.effectiveFrom = effectiveFrom;
        this.remarks = remarks;
        this.header1 = header1;
        this.header2 = header2;
        this.header3 = header3;
        this.designationName = designationName;
        this.telephoneNo = telephoneNo;
        this.email = email;
        this.website = website;
        this.faxNo = faxNo;
        this.desktopApplication = desktopApplication;
        this.digitalSignature = digitalSignature;
        this.stockUpdation = stockUpdation;
        this.ninNo = ninNo;
        this.latitude = latitude;
        this.longitude = longitude;
    }

    public DrugWarehouse() {

    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getStoreName() {
        return storeName;
    }

    public void setStoreName(String storeName) {
        this.storeName = storeName;
    }

    public DrugStoreType getDrugStoreType() {
        return drugStoreType;
    }

    public void setDrugStoreType(DrugStoreType drugStoreType) {
        this.drugStoreType = drugStoreType;
    }

    public String getDistrict() {
        return district;
    }

    public void setDistrict(String district) {
        this.district = district;
    }

    public String getLocation() {
        return location;
    }

    public void setLocation(String location) {
        this.location = location;
    }

    public Integer getNoOfBeds() {
        return noOfBeds;
    }

    public void setNoOfBeds(Integer noOfBeds) {
        this.noOfBeds = noOfBeds;
    }

    public Double getDistanceInKm() {
        return distanceInKm;
    }

    public void setDistanceInKm(Double distanceInKm) {
        this.distanceInKm = distanceInKm;
    }

    public Boolean getVirtualStore() {
        return VirtualStore;
    }

    public void setVirtualStore(Boolean virtualStore) {
        VirtualStore = virtualStore;
    }

    public String getDistrictStoreName() {
        return districtStoreName;
    }

    public void setDistrictStoreName(String districtStoreName) {
        this.districtStoreName = districtStoreName;
    }

    public AreaType getAreaType() {
        return areaType;
    }

    public void setAreaType(AreaType areaType) {
        this.areaType = areaType;
    }

    public String getMobileNo() {
        return mobileNo;
    }

    public void setMobileNo(String mobileNo) {
        this.mobileNo = mobileNo;
    }

    public String getStoreCode() {
        return storeCode;
    }

    public void setStoreCode(String storeCode) {
        this.storeCode = storeCode;
    }

    public OwnerType getOwnerType() {
        return ownerType;
    }

    public void setOwnerType(OwnerType ownerType) {
        this.ownerType = ownerType;
    }

    public String getAssociatedEmployee() {
        return associatedEmployee;
    }

    public void setAssociatedEmployee(String associatedEmployee) {
        this.associatedEmployee = associatedEmployee;
    }

    public Boolean getTimeBound() {
        return TimeBound;
    }

    public void setTimeBound(Boolean timeBound) {
        TimeBound = timeBound;
    }

    public LocalDate getEffectiveFrom() {
        return effectiveFrom;
    }

    public void setEffectiveFrom(LocalDate effectiveFrom) {
        this.effectiveFrom = effectiveFrom;
    }

    public String getRemarks() {
        return remarks;
    }

    public void setRemarks(String remarks) {
        this.remarks = remarks;
    }

    public String getHeader1() {
        return header1;
    }

    public void setHeader1(String header1) {
        this.header1 = header1;
    }

    public String getHeader2() {
        return header2;
    }

    public void setHeader2(String header2) {
        this.header2 = header2;
    }

    public String getHeader3() {
        return header3;
    }

    public void setHeader3(String header3) {
        this.header3 = header3;
    }

    public String getDesignationName() {
        return designationName;
    }

    public void setDesignationName(String designationName) {
        this.designationName = designationName;
    }

    public String getTelephoneNo() {
        return telephoneNo;
    }

    public void setTelephoneNo(String telephoneNo) {
        this.telephoneNo = telephoneNo;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getWebsite() {
        return website;
    }

    public void setWebsite(String website) {
        this.website = website;
    }

    public String getFaxNo() {
        return faxNo;
    }

    public void setFaxNo(String faxNo) {
        this.faxNo = faxNo;
    }

    public DesktopApplication getDesktopApplication() {
        return desktopApplication;
    }

    public void setDesktopApplication(DesktopApplication desktopApplication) {
        this.desktopApplication = desktopApplication;
    }

    public DigitalSignature getDigitalSignature() {
        return digitalSignature;
    }

    public void setDigitalSignature(DigitalSignature digitalSignature) {
        this.digitalSignature = digitalSignature;
    }

    public StockUpdation getStockUpdation() {
        return stockUpdation;
    }

    public void setStockUpdation(StockUpdation stockUpdation) {
        this.stockUpdation = stockUpdation;
    }

    public String getNinNo() {
        return ninNo;
    }

    public void setNinNo(String ninNo) {
        this.ninNo = ninNo;
    }

    public Double getLatitude() {
        return latitude;
    }

    public void setLatitude(Double latitude) {
        this.latitude = latitude;
    }

    public Double getLongitude() {
        return longitude;
    }

    public void setLongitude(Double longitude) {
        this.longitude = longitude;
    }
}

