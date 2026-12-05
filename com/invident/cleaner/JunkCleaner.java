package com.invident.cleaner;

import java.io.File;

public class JunkCleaner {

    private static final String[] HEDEF_DIZINLER = {
        System.getProperty("user.home") + "/.cache",
        "/tmp"
    };

    public void tarananDosyalariGoster() {
        long silinenToplamBoyut = 0;

        for (String dizinYolu : HEDEF_DIZINLER) {
            File dizin = new File(dizinYolu);
            if (dizin.exists() && dizin.isDirectory()) {
                long boyut = klasorIceriginiTemizle(dizin);
                silinenToplamBoyut += boyut;
                double boyutMb = boyut / (1024.0 * 1024);
                System.out.printf("Temizlendi: %s (%.2f MB)\n", dizinYolu, boyutMb);
            } else {
                System.out.printf("Atlandı: %s bulunamadı.\n", dizinYolu);
            }
        }

        double toplamMb = silinenToplamBoyut / (1024.0 * 1024);
        System.out.printf("\nToplam Temizlenen Alan: %.2f MB\n", toplamMb);
    }

    private long klasorIceriginiTemizle(File klasor) {
        long uzunluk = 0;
        File[] dosyalar = klasor.listFiles();
        
        if (dosyalar != null) {
            for (File dosya : dosyalar) {
                try {
                    if (dosya.isDirectory()) {
                        uzunluk += klasorIceriginiTemizle(dosya);
                        dosya.delete();
                    } else {
                        long dosyaBoyutu = dosya.length();
                        if (dosya.delete()) {
                            uzunluk += dosyaBoyutu;
                        }
                    }
                } catch (Exception ignored) {}
            }
        }
        return uzunluk;
    }
}