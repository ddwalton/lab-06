package com.example.listycity;

public class City implements Comparable<City> {
    private String city;
    public String province;

    public String getCity() {
        return city;
    }

    public void setCity(String city) {
        this.city = city;
    }

    public String getProvince() {
        return province;
    }

    public void setProvince(String province) {
        this.province = province;
    }

    public City(String city, String province) {
        this.city = city;
        this.province = province;
    }
    /**
     * Compares the City name of this to another City's name
     * @param o
     *      The city you would like to compare to this
     * @return
     *      -1 if less than, 0 if equal, 1 if greater than
     */
    @Override
    public int compareTo(City o) {
        return this.city.compareTo(o.getCity());
    }
}