package com.project.smartcommunity.config;

import com.project.smartcommunity.model.User;
import com.project.smartcommunity.model.WasteCategory;
import com.project.smartcommunity.model.WasteTransaction;
import com.project.smartcommunity.repository.CategoryRepository;
import com.project.smartcommunity.repository.TransactionRepository;
import com.project.smartcommunity.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

// Class ini akan otomatis dijalankan oleh Spring Boot saat aplikasi pertama kali start
@Component
public class DataSeeder implements CommandLineRunner {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private CategoryRepository categoryRepository;

    @Autowired
    private TransactionRepository transactionRepository;

    @Override
    public void run(String... args) throws Exception {
        // Cek apakah database masih kosong. Jika kosong, kita isi otomatis!
        if (userRepository.count() == 0) {
            
            System.out.println("Memasukkan Data Dummy ke Database...");

            // 1. Buat 1 Data Warga
            User warga1 = new User();
            warga1.setNamaLengkap("Budi Santoso");
            warga1.setNomorHp("081234567890");
            warga1.setEmail("budi@gmail.com");
            userRepository.save(warga1);

            // 2. Buat 2 Data Kategori Sampah
            WasteCategory organik = new WasteCategory();
            organik.setNamaKategori("Organik (Sisa Makanan)");
            organik.setHargaPerKg(2000.0);
            categoryRepository.save(organik);

            WasteCategory anorganik = new WasteCategory();
            anorganik.setNamaKategori("Anorganik (Botol Plastik)");
            anorganik.setHargaPerKg(5000.0);
            categoryRepository.save(anorganik);

            // 3. Buat 2 Data Riwayat Setoran Sampah untuk Budi
            WasteTransaction transaksi1 = new WasteTransaction();
            transaksi1.setUser(warga1);
            transaksi1.setCategory(anorganik);
            transaksi1.setBeratKg(2.5); // 2.5 Kg
            transaksi1.setTotalHarga(2.5 * 5000.0);
            transactionRepository.save(transaksi1);

            WasteTransaction transaksi2 = new WasteTransaction();
            transaksi2.setUser(warga1);
            transaksi2.setCategory(organik);
            transaksi2.setBeratKg(5.0); // 5 Kg
            transaksi2.setTotalHarga(5.0 * 2000.0);
            transactionRepository.save(transaksi2);

            System.out.println("✅ Data Dummy Berhasil Ditambahkan!");
        }
    }
}