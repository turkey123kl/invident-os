package com.invident.monitor;

import java.io.File;
import java.lang.management.ManagementFactory;
import com.sun.management.OperatingSystemMXBean;

public class SystemMonitor {

    private final OperatingSystemMXBean osBean;

    public SystemMonitor() {
        this.osBean = (OperatingSystemMXBean) ManagementFactory.getOperatingSystemMXBean();
    }

    public void donanimRontgeniCek() {
        System.out.println("==========================================");
        System.out.println("   INVIDENT OS - SİSTEM (JAVA)   ");
        System.out.println("==========================================");

        
        String osAdi = System.getProperty("os.name");
        String osSurum = System.getProperty("os.version");
        String mimari = System.getProperty("os.arch");
        System.out.printf("Sistem: %s %s (%s)%n", osAdi, osSurum, mimari);

        
        int cekirdek = osBean.getAvailableProcessors();
        double sistemCpuYuku = osBean.getCpuLoad() * 100;
        System.out.printf("[CPU] Çekirdek Sayısı: %d | Anlık Sistem Yükü: %%%.2f%n", cekirdek, sistemCpuYuku);

        
        long toplamRamByte = osBean.getTotalMemorySize();
        long bosRamByte = osBean.getFreeMemorySize();
        long kullanilanRamByte = toplamRamByte - bosRamByte;

        double toplamRamGb = toplamRamByte / (1024.0 * 1024 * 1024);
        double kullanilanRamGb = kullanilanRamByte / (1024.0 * 1024 * 1024);
        double ramYuzde = (kullanilanRamByte * 100.0) / toplamRamByte;

        System.out.printf("[RAM] Kullanım: %%%.2f (%.2f GB / %.2f GB)%n", ramYuzde, kullanilanRamGb, toplamRamGb);

        
        File kokDizin = new File("/");
        long toplamDiskByte = kokDizin.getTotalSpace();
        long bosDiskByte = kokDizin.getFreeSpace();
        double toplamDiskGb = toplamDiskByte / (1024.0 * 1024 * 1024);
        double bosDiskGb = bosDiskByte / (1024.0 * 1024 * 1024);

        System.out.printf("[DİSK] Boş Alan: %.2f GB / %.2f GB%n", bosDiskGb, toplamDiskGb);
        System.out.println("==========================================");
    }
}