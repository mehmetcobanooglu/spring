package com.jpa.jpa_performans.controller;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import com.jpa.jpa_performans.entity.Musteri;
import com.jpa.jpa_performans.service.MusteriService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/musteriler")
@RequiredArgsConstructor
public class MusteriController {

    private final MusteriService musteriService;

    @GetMapping
    public List<Musteri> tumMusterileriGetir() {
        return musteriService.tumMusterileriGetir();
    }

    @PostMapping
    public Musteri musteriEkle(@RequestBody Musteri musteri) {
        return musteriService.musteriEkle(musteri);
    }

    @GetMapping("/siparislerle")
    public List<Musteri> siparislerleGetir() {
        return musteriService.tumMusterileriSiparisleriyleGetir();
    }

    @GetMapping("/entity-graph")
    public List<Musteri> entityGraphIleGetir() {
        return musteriService.entityGraphIleGetir();
    }

    @GetMapping("/batch-test")
    public List<Musteri> batchFetchTest() {
        return musteriService.batchFetchTest();
    }

    @PutMapping("/persistence/{id}")
    public Musteri persistenceContext(@PathVariable Long id) {
        return musteriService.persistenceContext(id);
    }

    @PutMapping("/dirty-checking/{id}")
    public String dirtyCheckingTest(@PathVariable Long id) {
        return musteriService.dirtyCheckingTest(id);
    }

    @PutMapping("/detached-test/{id}")
    public String detachedDirtyCheckingTest(@PathVariable Long id) {
        return musteriService.detachedDirtyCheckingTest(id);
    }

    @PutMapping("/merge-test/{id}")
    public String mergeTest(@PathVariable Long id) {
        return musteriService.mergeTest(id);
    }

    @PutMapping("/flush-test/{id}")
    public String flushTest(@PathVariable Long id) {
        return musteriService.flushTest(id);
    }

    @PutMapping("/clear-test/{id}")
    public String clearTest(@PathVariable Long id) {
        return musteriService.clearTest(id);
    }

    @PutMapping("/flush-clear-test/{id}")
    public String flushClearTest(@PathVariable Long id) {
        return musteriService.flushClearTest(id);
    }

    @GetMapping("/first-level-cache")
    public void firstLevelCacheTest() {
        musteriService.firstLevelCacheTest();
    }

    @GetMapping("/sayfali")
    public Page<Musteri> musterileriSayfaliGetir(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "5") int size,
            @RequestParam(defaultValue = "id") String sortBy,
            @RequestParam(defaultValue = "asc") String direction) {

        return musteriService.musterileriSayfaliGetir(page, size, sortBy, direction);
    }

    @GetMapping("/filtrele")
    public List<Musteri> ismeGoreMusteriGetir(@RequestParam String name) {
        return musteriService.ismeGoreMusteriGetir(name);
    }

    @GetMapping("/soyadaGoreFiltrele")
    public List<Musteri> soyadaGoreMusteriGetir(@RequestParam String soyad) {
        return musteriService.soyadaGoreMusteriGetir(soyad);
    }

    @GetMapping("/filtrele-isme-soyada-gore")
    public List<Musteri> ismeVeSoyadaGore(@RequestParam String name, @RequestParam String soyad) {
        return musteriService.ismeVeSoyadaGoreFiltrele(name, soyad);
    }

    @GetMapping("/filtrele-isim-veya-soyad")
    public List<Musteri> ismeVeyaSoyadaGore(@RequestParam String name, @RequestParam String soyad) {
        return musteriService.ismeVeyaSoyadaGoreFiltrele(name, soyad);
    }

    @GetMapping("/isme-gore-arama")
    public List<Musteri> ismeGoreArama(@RequestParam String name) {
        return musteriService.ismeGoreArama(name);
    }

    @GetMapping("/filtreye-gore")
    public List<Musteri> dinamikFiltre(@RequestParam String name, @RequestParam String soyad) {
        return musteriService.dinamikFiltre(name, soyad);
    }

    @PutMapping("/optimistic-test/{id}")
    public String optimisticTest(@PathVariable Long id, @RequestParam String name) {
        musteriService.musteriGuncelle(id, name);
        return "Müşteri Güncellendi: " + name;
    }

    @PutMapping("/optimistic-conflict-test/{id}")
    public String optimisticConflictTest(@PathVariable Long id) {
        musteriService.optimisticConflictTest(id);
        return "Optimistic Locking testi tamamlandı";
    }
}
