package com.jpa.jpa_performans.specification;

import com.jpa.jpa_performans.entity.Musteri;

import jakarta.persistence.criteria.CriteriaBuilder;

import jakarta.persistence.criteria.Predicate;
import org.springframework.data.jpa.domain.Specification;

public class MusteriSpecification {

    public static Specification<Musteri> ismeGoreFiltrele(String name) {
        return (root, query, criteriaBuilder) -> criteriaBuilder.equal(root.get("name"), name);
    }

    public static Specification<Musteri> soyadaGoreFiltrele(String soyad) {
        return (root, query, criteriaBuilder) -> criteriaBuilder.equal(root.get("soyad"), soyad);
    }

    public static Specification<Musteri> ismeGoreArama(String name) {
        return (root, query, criteriaBuilder) -> criteriaBuilder.like(root.get("name"), "%" + name + "%");
    }

    public static Specification<Musteri> dinamikFiltre(String name, String soyad) {

        return (root, query, criteriaBuilder) -> {
            Predicate predicate = criteriaBuilder.conjunction();

            if (name != null && !name.isEmpty()) {
                predicate = criteriaBuilder.and(
                        predicate,
                        criteriaBuilder.equal(root.get("name"), name));
            }

            if (soyad != null && !soyad.isEmpty()) {
                predicate = criteriaBuilder.and(
                        predicate,
                        criteriaBuilder.equal(root.get("soyad"), soyad));
            }

            return predicate;
        };
    }
}
