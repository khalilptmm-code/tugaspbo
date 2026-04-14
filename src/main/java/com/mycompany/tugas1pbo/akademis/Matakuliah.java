   package com.mycompany.tugas1pbo.akademis;

public class Matakuliah {
    public String kodeMk;
    public String namaMk;

    public Matakuliah (String kodeMk, String namaMk) {
        this.kodeMk = kodeMk;
        this.namaMk = namaMk;
    }

    public void tampilMatkul() {
        System.out.println("kode Mata Kuliah      : " + kodeMk);
        System.out.println("Nama Mata Kuliah      : " + namaMk);
    }
}
