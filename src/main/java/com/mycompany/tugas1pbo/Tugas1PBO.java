package com.mycompany.Tugas1PBO;

import com.mycompany.tugas1pbo.akademis.Matakuliah;

public class Tugas1PBO {
    public static void main(String[] args) {
        Mahasiswa mhs = new Mahasiswa ("2410010632", "Muhammad Khalil", 3.8, 4);
        
        System.out.println("=== DATA MAHASISWA ===");
        mhs.tampil();
        
        Matakuliah mk = new Matakuliah ("FB01", "PBO");
        
        System.out.println("=== DATA MATAKULIAH ===");
        mk.tampilMatkul();
        
    }
}
