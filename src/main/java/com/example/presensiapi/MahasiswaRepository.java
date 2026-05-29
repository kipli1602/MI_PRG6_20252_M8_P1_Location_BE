package com.example.presensiapi;

import org.springframework.data.jpa.repository.JpaRepository;

public interface MahasiswaRepository
        extends JpaRepository<Mahasiswa, String> {
}