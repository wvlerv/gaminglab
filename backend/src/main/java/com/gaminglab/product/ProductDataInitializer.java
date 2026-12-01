package com.gaminglab.product;

import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;
import lombok.RequiredArgsConstructor;
import java.math.BigDecimal;
import java.util.Map;
import java.util.Set;

@Component
@RequiredArgsConstructor
public class ProductDataInitializer implements CommandLineRunner {
    private final ProductRepository repository;


    @Override
    public void run(String... args) {
        save("Viper V3 Pro", "Mouse", "Razer", "PC", "Ultralight. Unstoppable.",
            "6599", 0, false, false, true, 0,
            "The Razer Viper V3 Pro delivers tournament-grade tracking and ultra-fast wireless response in an ultra-lightweight 59 g body.",
            "59 g", "Wireless", "30K optical sensor, 8000 Hz polling", "Up to 95 hours",
            Set.of("PC", "PlayStation 5", "Xbox Series X/S", "Nintendo Switch"),
            Set.of("#FFFFFF"), Set.of("Wireless", "Ultra-lightweight", "RGB lighting", "High-precision sensor"),
            "4.80", 25, "/images/products/viper-v3-pro.png");

        save("Logitech G PRO X 2", "Headset", "Logitech", "PC", "Immersive audio experience.",
            "10999", 0, true, true, true, 30,
            "Professional wireless headset with graphene drivers, clear directional sound and a detachable broadcast-quality microphone.",
            "318 g", "Wireless / USB / 3.5 mm", "Graphene 50 mm drivers", "Up to 50 hours",
            Set.of("PC", "PlayStation 5", "Nintendo Switch"),
            Set.of("#000000", "#E91E63", "#FFFFFF"), Set.of("Wireless", "Bluetooth", "Detachable microphone", "Surround sound"),
            "4.70", 18, "/images/products/Logitech G PRO X 2 LIGHTSPEED - Black.png",
            Map.of("#000000", "/images/products/Logitech G PRO X 2 LIGHTSPEED - Black.png",
                   "#E91E63", "/images/products/Logitech G PRO X 2 LIGHTSPEED - Magenta.png",
                   "#FFFFFF", "/images/products/Logitech G PRO X 2 LIGHTSPEED - White.png"));

        save("Hator Rockfall 3", "Keyboard", "Hator", "PC", "Wireless mechanical precision.",
            "4499", 15, true, true, true, 18,
            "Compact wireless mechanical keyboard with tactile switches, per-key RGB backlighting and a durable aluminum top frame.",
            "790 g", "2.4 GHz wireless / USB-C", "Hator HS Optic switches", "Up to 100 hours",
            Set.of("PC", "PlayStation 5", "Xbox Series X/S"),
            Set.of("#111111", "#FFFFFF"), Set.of("Wireless", "RGB lighting", "Mechanical switches", "Hot-swappable"),
            "4.60", 42, "/images/products/HATOR Rockfall 3 TKL Wireless - Black.png",
            Map.of("#111111", "/images/products/HATOR Rockfall 3 TKL Wireless - Black.png",
                   "#FFFFFF", "/images/products/HATOR Rockfall 3 TKL Wireless - White.png"));

        save("DualSense Edge", "Controller", "Sony", "PlayStation 5", "Pro-level control and customization.",
            "9299", 0, true, false, true, 12,
            "Premium PlayStation 5 controller with replaceable stick modules, adjustable triggers and programmable rear buttons.",
            "325 g", "Wireless / USB-C", "Dual actuators and adaptive triggers", "Up to 10 hours",
            Set.of("PlayStation 5", "PC"),
            Set.of("#111111"), Set.of("Wireless", "Bluetooth", "Custom profiles", "Adaptive triggers", "Replaceable sticks"),
            "4.50", 31, "/images/products/dualsense-edge.png");

        save("Razer Basilisk V3", "Mouse", "Razer", "PC", "Ergonomic, customizable gaming mouse.",
            "3799", 0, true, false, false, 8,
            "Ergonomic RGB gaming mouse with an iconic thumb rest, customizable scroll resistance and precise optical tracking.",
            "101 g", "Wired USB", "26K optical sensor", "Not applicable",
            Set.of("PC"),
            Set.of("#111111"), Set.of("Wired", "RGB lighting", "Programmable buttons", "Ergonomic"),
            "4.40", 67, "/images/products/razer-basilisk-v3.png");

        save("SteelSeries Arctis Nova", "Headset", "SteelSeries", "PlayStation 5", "High-fidelity wireless gaming headset.",
            "7999", 10, true, true, false, 6,
            "Comfortable wireless gaming headset with low-latency 2.4 GHz connection and clear noise-cancelling microphone.",
            "277 g", "2.4 GHz wireless / USB-C", "Nova acoustic system", "Up to 40 hours",
            Set.of("PC", "PlayStation 5", "Xbox Series X/S", "Nintendo Switch", "Mobile"),
            Set.of("#111111", "#E91E63", "#FFFFFF"), Set.of("Wireless", "Bluetooth", "Noise-cancelling microphone", "Spatial audio"),
            "4.30", 36, "/images/products/SteelSeries Arctis Nova 7 Wireless Gen 2 - Black.png",
            Map.of("#111111", "/images/products/SteelSeries Arctis Nova 7 Wireless Gen 2 - Black.png",
                   "#E91E63", "/images/products/SteelSeries Arctis Nova 7 Wireless Gen 2 - Magenta.png",
                   "#FFFFFF", "/images/products/SteelSeries Arctis Nova 7 Wireless Gen 2 - White.png"));

        save("Xbox Wireless Controller", "Controller", "Microsoft", "Xbox Series X/S", "Wireless controller for Xbox and PC.",
            "2499", 0, true, false, false, 24,
            "Modern Xbox controller with textured grips, hybrid D-pad and low-latency wireless support for console and PC.",
            "287 g", "Wireless / USB-C", "Standard Hall-effectless analog sticks", "Up to 40 hours with replaceable batteries",
            Set.of("Xbox Series X/S", "PC", "Android", "iOS"),
            Set.of("#111111"), Set.of("Wireless", "Bluetooth", "Textured grips", "Share button"),
            "4.60", 54, "/images/products/dualsense-edge.png");

        save("Nintendo Switch Pro Controller", "Controller", "Nintendo", "Nintendo Switch", "Comfortable control for every play session.",
            "3499", 0, true, false, false, 16,
            "Ergonomic Nintendo Switch controller with motion control, HD rumble and NFC support for Amiibo.",
            "246 g", "Wireless Bluetooth / USB-C", "Motion sensors and HD rumble", "Up to 40 hours",
            Set.of("Nintendo Switch", "PC", "Android"),
            Set.of("#111111"), Set.of("Wireless", "Bluetooth", "Motion control", "Amiibo NFC", "HD rumble"),
            "4.70", 73, "/images/products/dualsense-edge.png");

        save("Razer BlackWidow V4", "Keyboard", "Razer", "PC", "Mechanical keyboard with RGB lighting.",
            "6999", 0, true, true, false, 10,
            "Full-size mechanical keyboard with tactile switches, programmable macro keys and individually illuminated keys.",
            "1130 g", "Wired USB", "Razer Green mechanical switches", "Not applicable",
            Set.of("PC"),
            Set.of("#111111", "#FFFFFF"), Set.of("Wired", "RGB lighting", "Mechanical switches", "Macro keys", "Media controls"),
            "4.40", 28, "/images/products/Razer BlackWidow V4 Tenkeyless HyperSpeed - Black.png",
            Map.of("#111111", "/images/products/Razer BlackWidow V4 Tenkeyless HyperSpeed - Black.png",
                   "#FFFFFF", "/images/products/Razer BlackWidow V4 Tenkeyless HyperSpeed - White.png"));

        save("Gaming Desktop Pro", "Desktop", "Corsair", "PC", "High-performance gaming desktop.",
            "48999", 5, true, false, true, 8,
            "Powerful ready-to-play desktop with liquid cooling, RGB lighting and modern high-end components.",
            "14 kg", "Power cable / USB / HDMI", "NVIDIA GeForce RTX 4070 Super", "650 W 80 Plus Gold",
            Set.of("PC", "Windows"), Set.of("#111111"),
            Set.of("RGB lighting", "Liquid cooling", "Wi-Fi 6", "Windows 11"),
            "4.70", 19, "/images/products/desktop.webp");

        save("ROG Zephyrus G14", "Laptop", "ASUS", "PC", "Compact gaming power.",
            "65999", 0, false, false, true, 0,
            "Premium 14-inch gaming laptop combining strong performance, a portable chassis and high-refresh display.",
            "1.50 kg", "USB-C / HDMI / Wi-Fi", "AMD Ryzen 9 / NVIDIA RTX 4060", "Up to 10 hours",
            Set.of("PC", "Windows"), Set.of("#111111"),
            Set.of("High refresh rate", "Lightweight", "Wi-Fi 6", "RGB keyboard"),
            "4.80", 34, "/images/products/laptop.png");

        save("ROG Swift OLED PG32UCDM", "Monitor", "ASUS", "PC", "Immersive 4K OLED gaming.",
            "43999", 8, true, false, true, 5,
            "32-inch 4K OLED monitor with ultra-fast response time, vivid colors and adaptive refresh rate.",
            "6.5 kg", "DisplayPort / HDMI / USB-C", "QD-OLED 3840 x 2160", "Not applicable",
            Set.of("PC", "PlayStation 5", "Xbox Series X/S"), Set.of("#111111"),
            Set.of("4K", "OLED", "240 Hz", "HDR", "Adaptive Sync"),
            "4.90", 21, "/images/products/monitor.png");

        save("Samsung 990 PRO 2TB", "Storage", "Samsung", "PC", "Extreme NVMe speed.",
            "7499", 10, true, false, false, 25,
            "PCIe 4.0 NVMe SSD designed for demanding games, professional workloads and fast system boot.",
            "9 g", "M.2 PCIe 4.0", "V-NAND 3D TLC", "Not applicable",
            Set.of("PC", "PlayStation 5"), Set.of("#111111"),
            Set.of("NVMe", "PCIe 4.0", "2 TB", "High endurance"),
            "4.80", 46, "/images/products/storage.png");

        save("Razer Gigantus V2 XXL", "Mat", "Razer", "PC", "Full-desk precision surface.",
            "1799", 0, true, false, false, 22,
            "Extra-large micro-weave mouse mat providing smooth tracking and a stable anti-slip rubber base.",
            "700 g", "Not applicable", "Micro-weave fabric", "Not applicable",
            Set.of("PC"), Set.of("#FFFFFF"),
            Set.of("Extra-large", "Anti-slip base", "Micro-weave", "Machine washable"),
            "4.60", 39, "/images/products/mat.webp");

        save("Razer Seiren V3 Mini", "Microphone", "Razer", "PC", "Compact USB streaming microphone.",
            "2499", 5, true, false, false, 14,
            "Supercardioid USB condenser microphone with tap-to-mute control and a compact desktop stand.",
            "630 g", "USB-C", "Supercardioid condenser", "Not applicable",
            Set.of("PC", "Mac"), Set.of("#111111"),
            Set.of("USB-C", "Tap-to-mute", "Supercardioid", "Streaming"),
            "4.50", 17, "/images/products/microphone.png");

        save("Logitech MX Brio", "Webcam", "Logitech", "PC", "Premium 4K streaming camera.",
            "8999", 0, true, false, true, 10,
            "Ultra HD webcam with sharp 4K video, advanced autofocus and adaptive light performance.",
            "137 g", "USB-C", "8.5 MP 4K sensor", "Not applicable",
            Set.of("PC", "Mac"), Set.of("#111111"),
            Set.of("4K", "Autofocus", "USB-C", "Dual noise-reduction microphones"),
            "4.70", 28, "/images/products/webcam.png");

        save("PlayStation 5 Slim", "Console", "Sony", "PlayStation 5", "Next-generation gaming console.",
            "24999", 0, true, false, true, 9,
            "Slim next-generation console with an ultra-fast SSD and support for immersive 4K gaming.",
            "3.2 kg", "HDMI / USB-C / Wi-Fi", "AMD Zen 2 / RDNA 2", "Not applicable",
            Set.of("PlayStation 5"), Set.of("#FFFFFF"),
            Set.of("4K", "Disc drive", "1 TB SSD", "Ray tracing", "Wi-Fi 6"),
            "4.90", 52, "/images/products/console.png");

        save("Razer Iskur V2", "Chair", "Razer", null, "Ergonomic gaming chair.",
            "18999", 10, true, false, true, 7,
            "High-back ergonomic chair with adjustable lumbar support and durable textured upholstery.",
            "30 kg", "Not applicable", "Not applicable", "Not applicable",
            Set.of(), Set.of("#E2AFC7"),
            Set.of("Lumbar support", "Adjustable armrests", "Gaming chair", "Ergonomic"),
            "4.60", 16, "/images/products/chair.webp");

        save("Arozzi Arena Desk", "Desk", "Arozzi", null, "Full-size gaming desk.",
            "12999", 0, true, false, false, 11,
            "Wide gaming desk with microfiber mouse surface and integrated cable management cutouts.",
            "36 kg", "Not applicable", "160 x 82 cm desktop", "Not applicable",
            Set.of(), Set.of("#111111"),
            Set.of("Full-width mouse surface", "Cable management", "Adjustable feet", "Ergonomic"),
            "4.50", 23, "/images/products/desk.png");
    }

    private Product save(String name, String category, String brand, String platform, String description,
                        String price, int discount, boolean inStock, boolean isNew, boolean popular,
                        int stock, String longDescription, String weight, String connection,
                        String sensor, String battery, Set<String> compatibility, Set<String> colors,
                        Set<String> features, String rating, int reviewCount, String imageUrl) {
        return save(name, category, brand, platform, description, price, discount, inStock, isNew, popular,
            stock, longDescription, weight, connection, sensor, battery, compatibility, colors, features,
            rating, reviewCount, imageUrl,
            colors.isEmpty() ? Map.of() : Map.of(colors.iterator().next(), imageUrl));
    }

    private Product save(String name, String category, String brand, String platform, String description,
                        String price, int discount, boolean inStock, boolean isNew, boolean popular,
                        int stock, String longDescription, String weight, String connection,
                        String sensor, String battery, Set<String> compatibility, Set<String> colors,
                        Set<String> features, String rating, int reviewCount, String imageUrl,
                        Map<String, String> colorImages) {
        Product p = repository.findByNameIgnoreCase(name).orElseGet(Product::new);
        p.setName(name);
        p.setCategory(ProductCategory.fromLabel(category));
        p.setBrand(brand);
        p.setPlatform(platform);
        p.setDescription(description);
        p.setLongDescription(longDescription);
        p.setPrice(new BigDecimal(price));
        p.setDiscountPercent(discount);
        p.setInStock(inStock && stock > 0);
        p.setIsNew(isNew);
        p.setPopular(popular);
        p.setStock(stock);
        p.setImageUrl(imageUrl);
        p.setWeight(weight);
        p.setConnection(connection);
        p.setSensor(sensor);
        p.setBattery(battery);
        p.setCompatibility(compatibility);
        p.setColors(colors);
        p.setFeatures(features);
        p.setColorImages(new java.util.HashMap<>(colorImages));
        p.setRating(new BigDecimal(rating));
        p.setReviewCount(reviewCount);
        return repository.save(p);
    }
}
