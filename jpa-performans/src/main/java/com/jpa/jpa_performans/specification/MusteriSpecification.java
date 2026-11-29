package com.jpa.jpa_performans.specification;

import com.jpa.jpa_performans.entity.Musteri;
import org.springframework.data.jpa.domain.Specification;

public class MusteriSpecification {

    public static Specification<Musteri> ismeGoreFiltrele(String name) {
        return (root, query, criteriaBuilder) -> criteriaBuilder.equal(root.get("name"), name);
    }

    public static Specification<Musteri> soyadaGoreFiltrele(String soyad) {
        return (root, query, criteriaBuilder) -> criteriaBuilder.equal(root.get("soyad"), soyad);
    }
}
