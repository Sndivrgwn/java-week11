/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */



package week11;

import java.io.Serializable;

/**
 *
 * @author W0309
 */
public class Mahasiswa implements Serializable{
    private static final long serialVersionUID = 1L;
    
    private String nim;
    private String nama;
    private double ipk;
    private transient String password;
    
    public Mahasiswa(String nim, String nama, double ipk, String password) {
        this.nim = nim;
        this.nama = nama;
        this.ipk = ipk;
        this.password = password;
    }
    
    @Override
    public String toString() {
        return "Mahasiswa{"+
                "nim'" + nim + '\'' +
                ", nama'" + nama + '\'' +
                ", ipk'" + ipk + '\'' +
                ", password'" + password + '\'' 
                + "}";
    }
}
