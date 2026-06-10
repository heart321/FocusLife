package com.focuslife.app.model;

import com.google.gson.annotations.SerializedName;

import java.util.List;

/**
 * 和风天气 — 城市搜索响应模型
 */
public class WeatherCity {

    @SerializedName("code")
    private String code;

    @SerializedName("location")
    private List<Location> location;

    public String getCode() { return code; }
    public void setCode(String code) { this.code = code; }

    public List<Location> getLocation() { return location; }
    public void setLocation(List<Location> location) { this.location = location; }

    public static class Location {
        @SerializedName("id")
        private String id;

        @SerializedName("name")
        private String name;

        @SerializedName("lat")
        private String lat;

        @SerializedName("lon")
        private String lon;

        @SerializedName("adm2")
        private String adm2;

        @SerializedName("adm1")
        private String adm1;

        @SerializedName("country")
        private String country;

        public String getId() { return id; }
        public void setId(String id) { this.id = id; }

        public String getName() { return name; }
        public void setName(String name) { this.name = name; }

        public String getLat() { return lat; }
        public void setLat(String lat) { this.lat = lat; }

        public String getLon() { return lon; }
        public void setLon(String lon) { this.lon = lon; }

        public String getAdm2() { return adm2; }
        public void setAdm2(String adm2) { this.adm2 = adm2; }

        public String getAdm1() { return adm1; }
        public void setAdm1(String adm1) { this.adm1 = adm1; }

        public String getCountry() { return country; }
        public void setCountry(String country) { this.country = country; }
    }
}
