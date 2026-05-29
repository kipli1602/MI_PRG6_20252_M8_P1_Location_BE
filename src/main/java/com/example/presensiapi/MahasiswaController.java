package com.example.presensiapi;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.Base64;
import java.util.Map;

@RestController
@RequestMapping("/api/mahasiswa")
@CrossOrigin(origins = "*")
public class MahasiswaController {

    @Autowired
    private MahasiswaRepository repository;

    // GET mahasiswa
    @GetMapping("/{nim}")
    public ResponseEntity<?> getMahasiswa(
            @PathVariable String nim
    ) {

        return repository.findById(nim)
                .map(mhs -> {

                    String base64 = Base64.getEncoder()
                            .encodeToString(mhs.getFotoMhs());

                    return ResponseEntity.ok(
                            Map.of(
                                    "nimMhs", mhs.getNimMhs(),
                                    "namaMhs", mhs.getNamaMhs(),
                                    "fotoMhs", base64
                            )
                    );
                })
                .orElse(ResponseEntity.notFound().build());
    }

    // Upload/update foto
    @Transactional
    @PostMapping("/upload")
    public ResponseEntity<?> uploadProfile(
            @RequestParam("nim") String nim,
            @RequestParam("nama") String nama,
            @RequestParam("foto") MultipartFile file
    ) throws IOException {

        Mahasiswa mhs = repository.findById(nim)
                .orElse(new Mahasiswa());

        mhs.setNimMhs(nim);
        mhs.setNamaMhs(nama);
        mhs.setFotoMhs(file.getBytes());

        repository.save(mhs);

        return ResponseEntity.ok(
                "Data berhasil diperbarui"
        );
    }
}