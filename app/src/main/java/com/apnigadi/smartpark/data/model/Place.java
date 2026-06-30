package com.apnigadi.smartpark.data.model;


public class Place {

    private String placeId;
    private String placeName;
    private String category;
    private String address;
    private int totalSlots;
    private int availableSlots;

    public Place() {
    }

    public Place(String placeId,
                 String placeName,
                 String category,
                 String address,
                 int totalSlots,
                 int availableSlots) {

        this.placeId = placeId;
        this.placeName = placeName;
        this.category = category;
        this.address = address;
        this.totalSlots = totalSlots;
        this.availableSlots = availableSlots;
    }

    public String getPlaceId() {
        return placeId;
    }

    public String getPlaceName() {
        return placeName;
    }

    public String getCategory() {
        return category;
    }

    public String getAddress() {
        return address;
    }

    public int getTotalSlots() {
        return totalSlots;
    }

    public int getAvailableSlots() {
        return availableSlots;
    }
}