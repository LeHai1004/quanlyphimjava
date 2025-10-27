/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package main;

/**
 *
 * @author HOANG HAI
 */
public class Custommer extends Person{
    private String email;
    private String soCCCD;

    public Custommer(String email, String soCCCD, String ten, String soDienThoai) {
        super(ten, soDienThoai);
        this.email = email;
        this.soCCCD = soCCCD;
    }

    public String getEmail() {
        return email;
    }

    public String getSoCCCD() {
        return soCCCD;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public void setSoCCCD(String soCCCD) {
        this.soCCCD = soCCCD;
    }
    
}
