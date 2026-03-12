package com.mycompany.objekdankelas;

/**
 * @author sasa
 */
public class PersegiPanjang {
    
    int panjang;
    int lebar;
    
    PersegiPanjang(){
        panjang = 1;
        lebar = 1;
    }
    
    PersegiPanjang(int panjangBaru, int lebarBaru){
        panjang = panjangBaru;
        lebar = lebarBaru;
    }
    
    double getLuas(){
        return panjang * lebar;
    }

    double getKeliling(){
        return 2 * (panjang + lebar);
    }

    void setPanjang(int panjangBaru){
        panjang = panjangBaru;
    }
    
    void setLebar(int lebarBaru){
        lebar = lebarBaru;
    }
    
}
