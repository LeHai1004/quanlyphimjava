/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package main;

import java.util.List;

/**
 *
 * @author HOANG HAI
 */
public class CinemaRoom {
    private String maPhong; // Thuộc tính tiếng Việt
    private String loaiPhong; // Thay enum bằng String ("2D", "3D", "IMAX")
    private int soLuongGhe; // Thuộc tính tiếng Việt

    public CinemaRoom(String maPhong, String loaiPhong, int soLuongGhe, List<Seat> danhSachGhe) {
        this.maPhong = maPhong;
        this.loaiPhong = loaiPhong;
        this.soLuongGhe = soLuongGhe;
        this.danhSachGhe = danhSachGhe;
    }

    
    private List<Seat> danhSachGhe;

    public String getMaPhong() {
        return maPhong;
    }

    public String getLoaiPhong() {
        return loaiPhong;
    }

    public int getSoLuongGhe() {
        return soLuongGhe;
    }

    public List<Seat> getDanhSachGhe() {
        return danhSachGhe;
    }
}
