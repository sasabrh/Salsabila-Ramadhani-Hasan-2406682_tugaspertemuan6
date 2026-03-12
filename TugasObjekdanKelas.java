package com.mycompany.objekdankelas;

/**
 * @author sasa
 */
public class TugasObjekdanKelas {

    public static void main(String[] args) {
        
        PersegiPanjang persegiPanjang1 = new PersegiPanjang();
        System.out.println("Luas persegi dengan panjang " +persegiPanjang1.panjang+ " dan lebar " +persegiPanjang1.lebar + " adalah " + persegiPanjang1.getLuas() + ", sedangkan kelilingnya adalah " + persegiPanjang1.getKeliling());
       
        PersegiPanjang persegiPanjang2 = new PersegiPanjang();
        persegiPanjang2.setPanjang(30);
        persegiPanjang2.setLebar(40);
        System.out.println("Luas persegi panjang dengan dengan panjang " +persegiPanjang2.panjang+ " dan lebar " +persegiPanjang2.lebar + " adalah " + persegiPanjang2.getLuas() + ", sedangkan kelilingnya adalah " + persegiPanjang2.getKeliling());
        
        PersegiPanjang persegiPanjang3 = new PersegiPanjang(25, 35);
        System.out.println("Luas persegi panjang dengan dengan panjang " +persegiPanjang3.panjang+ " dan lebar " +persegiPanjang3.lebar + " adalah " + persegiPanjang3.getLuas() + ", sedangkan kelilingnya adalah " + persegiPanjang3.getKeliling());
        
    }
}
