package com.gaminglab.product;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;
import lombok.RequiredArgsConstructor;

import jakarta.persistence.criteria.Predicate;
import java.math.BigDecimal;
import java.util.*;

@Service
@RequiredArgsConstructor
public class ProductService {
    private final ProductRepository repository;

    public Page<Product> search(String q, List<String> categories, List<String> brands,
                                List<String> platforms, List<String> features,
                                BigDecimal minPrice, BigDecimal maxPrice, Boolean inStock,
                                Pageable pageable) {
        Specification<Product> spec = (root, query, cb) -> {
            List<Predicate> predicates = new ArrayList<>();
            if (q != null && !q.trim().isEmpty()) {
                String value = "%" + q.trim().toLowerCase(Locale.ROOT) + "%";
                var featureJoin = root.joinSet("features", jakarta.persistence.criteria.JoinType.LEFT);
                predicates.add(cb.or(
                    cb.like(cb.lower(root.get("name")), value),
                    cb.like(cb.lower(root.get("brand")), value),
                    cb.like(cb.lower(root.get("category")), value),
                    cb.like(cb.lower(root.get("description")), value),
                    cb.like(cb.lower(featureJoin.as(String.class)), value)
                ));
            }
            if (categories != null && !categories.isEmpty()) {
                List<ProductCategory> categoryValues = categories.stream()
                    .map(value -> {
                        try { return ProductCategory.fromLabel(value); }
                        catch (IllegalArgumentException exception) { return null; }
                    })
                    .filter(Objects::nonNull)
                    .toList();
                if (categoryValues.isEmpty()) {
                    predicates.add(cb.disjunction());
                } else {
                    predicates.add(root.get("category").in(categoryValues));
                }
            }
            if (brands != null && !brands.isEmpty()) predicates.add(root.get("brand").in(brands));
            if (platforms != null && !platforms.isEmpty()) {
                var compatibilityJoin = root.joinSet("compatibility", jakarta.persistence.criteria.JoinType.LEFT);
                predicates.add(cb.or(
                    root.get("platform").in(platforms),
                    compatibilityJoin.in(platforms)
                ));
            }
            if (features != null && !features.isEmpty()) {
                var featureJoin = root.join("features");
                predicates.add(featureJoin.in(features));
            }
            if (minPrice != null) predicates.add(cb.greaterThanOrEqualTo(root.get("price"), minPrice));
            if (maxPrice != null) predicates.add(cb.lessThanOrEqualTo(root.get("price"), maxPrice));
            if (Boolean.TRUE.equals(inStock)) predicates.add(cb.equal(root.get("inStock"), true));
            if (query != null) query.distinct(true);
            return cb.and(predicates.toArray(Predicate[]::new));
        };
        return repository.findAll(spec, pageable);
    }

    public Optional<Product> findById(Long id) { return repository.findById(id); }
    public List<Product> newArrivals() { return repository.findTop6ByIsNewTrueOrderByIdDesc(); }
    public List<Product> popular() { return repository.findTop12ByPopularTrueOrderByIdDesc(); }
    public List<Product> frequentlyBoughtTogether(Long id) {
        Map<String, List<String>> linksByName = Map.ofEntries(
            Map.entry("Viper V3 Pro", List.of("Razer Gigantus V2 XXL", "Hator Rockfall 3", "Gaming Desktop Pro")),
            Map.entry("Logitech G PRO X 2", List.of("Gaming Desktop Pro", "Razer BlackWidow V4", "Razer Basilisk V3")),
            Map.entry("Arozzi Arena Desk", List.of("Razer Iskur V2", "Razer Basilisk V3", "Razer Gigantus V2 XXL")),
            Map.entry("Razer Iskur V2", List.of("Arozzi Arena Desk", "Razer Gigantus V2 XXL")),
            Map.entry("PlayStation 5 Slim", List.of("DualSense Edge", "ROG Swift OLED PG32UCDM", "SteelSeries Arctis Nova")),
            Map.entry("DualSense Edge", List.of("PlayStation 5 Slim", "SteelSeries Arctis Nova")),
            Map.entry("Xbox Wireless Controller", List.of("ROG Swift OLED PG32UCDM", "SteelSeries Arctis Nova")),
            Map.entry("Nintendo Switch Pro Controller", List.of("SteelSeries Arctis Nova")),
            Map.entry("Gaming Desktop Pro", List.of("ROG Swift OLED PG32UCDM", "Hator Rockfall 3", "Razer Basilisk V3", "Logitech G PRO X 2")),
            Map.entry("ROG Zephyrus G14", List.of("Razer Basilisk V3", "Razer Seiren V3 Mini", "Logitech MX Brio")),
            Map.entry("Razer BlackWidow V4", List.of("Razer Basilisk V3", "Razer Gigantus V2 XXL")),
            Map.entry("Hator Rockfall 3", List.of("Razer Basilisk V3", "Razer Gigantus V2 XXL")),
            Map.entry("Razer Basilisk V3", List.of("Razer BlackWidow V4", "Razer Gigantus V2 XXL", "Gaming Desktop Pro")),
            Map.entry("SteelSeries Arctis Nova", List.of("PlayStation 5 Slim", "DualSense Edge")),
            Map.entry("ROG Swift OLED PG32UCDM", List.of("Gaming Desktop Pro", "PlayStation 5 Slim")),
            Map.entry("Samsung 990 PRO 2TB", List.of("PlayStation 5 Slim", "Gaming Desktop Pro")),
            Map.entry("Razer Gigantus V2 XXL", List.of("Razer Basilisk V3", "Razer BlackWidow V4")),
            Map.entry("Razer Seiren V3 Mini", List.of("ROG Zephyrus G14", "Logitech MX Brio")),
            Map.entry("Logitech MX Brio", List.of("ROG Zephyrus G14", "Razer Seiren V3 Mini"))
        );

        return findById(id)
            .map(product -> linksByName.getOrDefault(product.getName(), List.of()).stream()
                .map(repository::findByNameIgnoreCase)
                .flatMap(Optional::stream)
                .distinct()
                .limit(4)
                .toList())
            .orElse(List.of());
    }

    public List<String> suggestions(String q, int limit) {
        if (q == null || q.trim().isEmpty()) return List.of();
        String needle = q.trim().toLowerCase(Locale.ROOT);
        LinkedHashSet<String> values = new LinkedHashSet<>();
        for (Product p : repository.findAll()) {
            if (p.getName().toLowerCase(Locale.ROOT).contains(needle)) values.add(p.getName());
            if (p.getBrand().toLowerCase(Locale.ROOT).contains(needle)) values.add(p.getBrand());
            if (p.getCategory().getLabel().toLowerCase(Locale.ROOT).contains(needle)) values.add(p.getCategory().getLabel());
            if (values.size() >= Math.max(limit, 1)) break;
        }
        return new ArrayList<>(values);
    }

    public ProductFilters filters() {
        List<Product> all = repository.findAll();
        return new ProductFilters(
            sorted(all.stream().map(Product::getCategory).filter(Objects::nonNull).map(ProductCategory::getLabel)),
            sorted(all.stream().map(Product::getBrand).filter(Objects::nonNull)),
            sorted(all.stream().map(Product::getPlatform).filter(Objects::nonNull)),
            sorted(all.stream().flatMap(p -> p.getFeatures().stream())));
    }

    private List<String> sorted(java.util.stream.Stream<String> values) {
        return values.filter(v -> !v.isBlank()).distinct().sorted(String.CASE_INSENSITIVE_ORDER).toList();
    }
}
