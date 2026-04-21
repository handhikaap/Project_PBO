package com.project.smartcommunity.controller;

import com.project.smartcommunity.model.WasteTransaction;
import com.project.smartcommunity.service.interfaces.TransactionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

// SYARAT: Layered Architecture (Controller memanggil Service Interface)
@RestController
@RequestMapping("/api/transactions")
public class TransactionController {

    @Autowired
    private TransactionService transactionService;

    // ENDPOINT 1: POST Tambah Data Transaksi
    @PostMapping
    public ResponseEntity<WasteTransaction> tambahSetoran(@RequestParam Long userId, 
                                                          @RequestParam Long categoryId, 
                                                          @RequestParam Double beratKg) {
        WasteTransaction transaksi = transactionService.catatSetoranBaru(userId, categoryId, beratKg);
        return new ResponseEntity<>(transaksi, HttpStatus.CREATED);
    }

    // ENDPOINT 2: GET Semua Data
    @GetMapping
    public ResponseEntity<List<WasteTransaction>> getAllTransaksi() {
        return ResponseEntity.ok(transactionService.dapatkanSemuaTransaksi());
    }

    // ENDPOINT 3: GET By ID
    @GetMapping("/{id}")
    public ResponseEntity<WasteTransaction> getTransaksiById(@PathVariable Long id) {
        return ResponseEntity.ok(transactionService.dapatkanTransaksiById(id));
    }

    // ENDPOINT 4: GET By Parameter (Riwayat by User)
    @GetMapping("/user/{userId}")
    public ResponseEntity<List<WasteTransaction>> getRiwayatUser(@PathVariable Long userId) {
        return ResponseEntity.ok(transactionService.dapatkanRiwayatUser(userId));
    }

    // ENDPOINT 5: DELETE Data
    @DeleteMapping("/{id}")
    public ResponseEntity<String> hapusTransaksi(@PathVariable Long id) {
        transactionService.hapusTransaksi(id);
        return ResponseEntity.ok("Transaksi berhasil dihapus");
    }
}