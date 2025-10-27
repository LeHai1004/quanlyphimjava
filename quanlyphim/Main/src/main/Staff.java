/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package main;

/**
 *
 * @author HOANG HAI
 */
public class Staff extends Person {
    private String chucVu; // Thuộc tính tiếng Việt
    private double luong; // Thuộc tính tiếng Việt

    public Staff(String chucVu, double luong, String ten, String soDienThoai) {
        super(ten, soDienThoai);
        this.chucVu = chucVu;
        this.luong = luong;
    }

    public void setChucVu(String chucVu) {
        this.chucVu = chucVu;
    }

    public void setLuong(double luong) {
        this.luong = luong;
    }

    public String getChucVu() {
        return chucVu;
    }

    public double getLuong() {
        return luong;
    }
    
}
