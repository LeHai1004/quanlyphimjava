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
public class Movie {
    private String ten; 
    private String theLoai; 
    private int thoiLuong; 
    private String gioiHanTuoi;
    public void xuatchieu(){};

    public Movie(String ten, String theLoai, int thoiLuong, String gioiHanTuoi) {
        this.ten = ten;
        this.theLoai = theLoai;
        this.thoiLuong = thoiLuong;
        this.gioiHanTuoi = gioiHanTuoi;
    }

    private List<Showtime> danhSachSuatChieu;
    
    
    public void themSuatChieu(Showtime suatChieu) {
        this.danhSachSuatChieu.add(suatChieu);
    }
    @Override
    public String toString() {
        return "Movie{" + "ten=" + ten + ", theLoai=" + theLoai + ", thoiLuong=" + thoiLuong + ", gioiHanTuoi=" + gioiHanTuoi + '}';
    }

    public void setTen(String ten) {
        this.ten = ten;
    }

    public void setTheLoai(String theLoai) {
        this.theLoai = theLoai;
    }

    public void setThoiLuong(int thoiLuong) {
        this.thoiLuong = thoiLuong;
    }

    public void setGioiHanTuoi(String gioiHanTuoi) {
        this.gioiHanTuoi = gioiHanTuoi;
    }

    public String getTen() {
        return ten;
    }

    public String getTheLoai() {
        return theLoai;
    }

    public int getThoiLuong() {
        return thoiLuong;
    }

    public String getGioiHanTuoi() {
        return gioiHanTuoi;
    }
}
