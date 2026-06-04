/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package week11;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author W0309
 */
public class Main 
{
//    simpan ke file
    public static void serialisasi(String filepath, Object obj)
    {
        try(ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(filepath)))
        {
            oos.writeObject(obj);
            System.out.println("Serialisasi berhasil. File disimpan ke: " + filepath);
        } catch(IOException e) 
        {
            System.err.println("Error saat di serialisasi: " + e.getMessage());
        }
    }
    
//    baca dari file
    public static Object deserialisasi(String filepath) {
        try(ObjectInputStream ois = new ObjectInputStream(new FileInputStream(filepath))) {
            Object obj = ois.readObject();
            System.out.println("Deserialisasi berhasil. Object dibaca dari: " + filepath);
            return obj;
        } catch(IOException | ClassNotFoundException e) {
            System.err.println("error saat deserialisasi: " + e.getMessage());
            return null;
        }
    }
    
    public static void main(String[] args) 
    {
      Mahasiswa mhs = new Mahasiswa("250414005", "Sandi Virgiawan", 4.00, "admin123");
      System.out.println("Object asli: " + mhs);
      
      String filepath = "mahasiswa.ser";
      serialisasi(filepath, mhs);
      
      Mahasiswa mhsHasil =(Mahasiswa) deserialisasi(filepath);
      if(mhsHasil != null) {
          System.out.println("Objek setelah diserialsisasi: " + mhsHasil);
      }
      
        System.out.println("serialisasi arraylist");
        
        List<Mahasiswa> daftar = new ArrayList<>();
        daftar.add(new Mahasiswa("250414009", "Nurkalam Abdurrahman", 4.00, "nun12344"));
        daftar.add(new Mahasiswa("250414008", "Muhammad Rafli", 4.00, "fli12admin31"));
        
        String filelist = "daftarmahasiswa.ser";
        serialisasi(filelist, daftar);
        
        List<Mahasiswa> hasilList = (List<Mahasiswa>) deserialisasi(filelist);
        if(hasilList != null) {
            for (Mahasiswa m: hasilList) {
                System.out.println(m);
            }
        }
    }
    
    
    
}
