package com.project.smartcommunity.service.impl;

import com.project.smartcommunity.exception.ResourceNotFoundException;
import com.project.smartcommunity.model.WasteTransaction;
import com.project.smartcommunity.repository.TransactionRepository;
import com.project.smartcommunity.service.interfaces.TransactionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

// SYARAT OOP: Interface (implementasi terpisah)
@Service
public class TransactionServiceImpl implements TransactionService {

    @Autowired
    private TransactionRepository transactionRepository;

    @Override
    public WasteTransaction catatSetoranBaru(Long userId, Long categoryId, Double beratKg) {
        WasteTransaction transaksi = new WasteTransaction();
        
        // Catatan: Di aplikasi nyata, kita akan mencari User dan Category dari DB dulu
        // menggunakan UserRepository dan CategoryRepository.
        // Untuk saat ini, kita set nilai perhitungannya langsung agar bisa berjalan.
        
        transaksi.setBeratKg(beratKg);
        transaksi.setTotalHarga(beratKg * 5000); // Asumsi harga per Kg adalah Rp 5.000
        
        return transactionRepository.save(transaksi);
    }

    @Override
    public List<WasteTransaction> dapatkanSemuaTransaksi() {
        return transactionRepository.findAll();
    }

    @Override
    public WasteTransaction dapatkanTransaksiById(Long id) {
        return transactionRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Transaksi dengan ID " + id + " tidak ditemukan"));
    }

    @Override
    public List<WasteTransaction> dapatkanRiwayatUser(Long userId) {
        return transactionRepository.findByUserId(userId);
    }

    @Override
    public void hapusTransaksi(Long id) {
        WasteTransaction transaksi = dapatkanTransaksiById(id);
        transactionRepository.delete(transaksi);
    }
}