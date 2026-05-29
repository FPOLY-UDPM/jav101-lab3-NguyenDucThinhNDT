package model;

public class Student {
    private int id;
    private String maSV;
    private String hoTen;

    public Student() {
    }

    public Student(int id, String maSV, String hoTen) {
        this.id = id;
        this.maSV = maSV;
        this.hoTen = hoTen;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getMaSV() {
        return maSV;
    }

    public void setMaSV(String maSV) {
        this.maSV = maSV;
    }

    public String getHoTen() {
        return hoTen;
    }

    public void setHoTen(String hoTen) {
        this.hoTen = hoTen;
    }
}