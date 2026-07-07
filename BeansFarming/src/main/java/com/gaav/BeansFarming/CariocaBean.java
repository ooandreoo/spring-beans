package com.gaav.BeansFarming;

public class CariocaBean {
    public String getTaste() {
        return taste;
    }

    public void setTaste(String taste) {
        this.taste = taste;
    }

    public String getSize() {
        return size;
    }

    public void setSize(String size) {
        this.size = size;
    }

    public Boolean getSafeToEat() {
        return safeToEat;
    }

    public void setSafeToEat(Boolean safeToEat) {
        this.safeToEat = safeToEat;
    }

    private String taste;
    private String size;
    private Boolean safeToEat;


    @Override
    public String toString() {
        return "CariocaBean{" +
                "taste='" + taste + '\'' +
                ", size='" + size + '\'' +
                ", safeToEat=" + safeToEat +
                '}';
    }
}
