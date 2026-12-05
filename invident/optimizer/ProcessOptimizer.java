package com.invident.optimizer;

import java.util.Optional;

public class ProcessOptimizer {

    
    public void aktifSurecleriListele() {
        System.out.println("==========================================");
        System.out.println("  INVIDENT OS - OPTİMİZER (JAVA)      ");
        System.out.println("==========================================");

        String mevcutKullanici = System.getProperty("user.name");
        System.out.println("Aktif Kullanıcı: " + mevcutKullanici);
        System.out.println("------------------------------------------");

        ProcessHandle.allProcesses()
            .filter(ProcessHandle::isAlive)
            .filter(p -> p.info().user().orElse("").equals(mevcutKullanici))
            .limit(15)
            .forEach(p -> {
                long pid = p.pid();
                String komut = p.info().command().orElse("Bilinmeyen Süreç");
                String kisaAd = komut.contains("/") ? komut.substring(komut.lastIndexOf("/") + 1) : komut;
                System.out.printf("[PID: %-6d] -> %s%n", pid, kisaAd);
            });

        System.out.println("==========================================");
    }

    
    public boolean surecSonlandir(long pid) {
        Optional<ProcessHandle> hedefSurec = ProcessHandle.of(pid);
        if (hedefSurec.isPresent()) {
            ProcessHandle surec = hedefSurec.get();
            System.out.println("[İşlem] PID " + pid + " sonlandırılıyor...");
            return surec.destroy(); 
        } else {
            System.out.println("[Hata] PID " + pid + " bulunamadı.");
            return false;
        }
    }
}