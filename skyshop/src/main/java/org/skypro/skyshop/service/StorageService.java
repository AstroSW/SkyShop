package org.skypro.skyshop.service;

import org.skypro.skyshop.model.article.Article;
import org.skypro.skyshop.model.product.DiscountedProduct;
import org.skypro.skyshop.model.product.FixPriceProduct;
import org.skypro.skyshop.model.product.Product;
import org.skypro.skyshop.model.product.SimpleProduct;
import org.skypro.skyshop.model.search.Searchable;
import org.springframework.stereotype.Service;

import java.util.*;
import java.util.stream.Stream;

@Service
public class StorageService {
    private final Map<UUID, Product> products;
    private final Map<UUID, Article> articles;

    public StorageService() {
        products = new HashMap<>();
        articles = new HashMap<>();
        addStorageService();
    }

    public Map<UUID, Product> getProducts() {
        return products;
    }

    public Map<UUID, Article> getArticles() {
        return articles;
    }

    public List<Searchable> getSearchabls() {
        return Stream.concat(products.values().stream(), articles.values().stream()).toList();
    }

    public Optional<Product> getProductById(UUID id) {
        return Optional.ofNullable(products.get(id));
    }

    public void addStorageService() {
        UUID z = UUID.randomUUID();
        products.put(z, new SimpleProduct("Бананы", 170, z));
        z = UUID.randomUUID();
        products.put(z, new DiscountedProduct("Яблоки", 105, 10, z));
        z = UUID.randomUUID();
        products.put(z, new FixPriceProduct("Апельсины", z));
        z = UUID.randomUUID();
        products.put(z, new SimpleProduct("Хлеб", 18, z));
        z = UUID.randomUUID();
        products.put(z, new DiscountedProduct("Шоколад", 90, 35, z));
        z = UUID.randomUUID();
        products.put(z, new SimpleProduct("Яблоки", 248, z));

        z = UUID.randomUUID();
        products.put(z, new SimpleProduct("iPhone 16", 20999, z));
        z = UUID.randomUUID();
        products.put(z, new DiscountedProduct("Смартфон Xiaomi Redmi", 20999, 10, z));
        z = UUID.randomUUID();
        products.put(z, new FixPriceProduct("Смартфон Samsung Galaxy", z));
        z = UUID.randomUUID();
        products.put(z, new SimpleProduct("Смартфон POCO X9", 35499, z));
        z = UUID.randomUUID();
        products.put(z, new DiscountedProduct("Смартфон HONOR V312", 29499, 35, z));

        z = UUID.randomUUID();
        articles.put(z, new Article("Apple iPhone", "iPhone 16 создан вместе с Apple Intelligence, персональной интеллектуальной системой, которая помогает вам писать, выражать себя и выполнять задачи без усилий. Благодаря новаторской защите конфиденциальности вы можете быть уверены, что никто другой не сможет получить доступ к вашим данным — даже Apple. Apple Intelligence разработан для защиты вашей конфиденциальности на каждом этапе . Он интегрирован в ядро \u200B\u200BiPhone посредством обработки на устройстве. Поэтому он знает о вашей личной информации, не собирая ее. ", z));
        z = UUID.randomUUID();
        articles.put(z, new Article("Смартфон Xiaomi", "Xiaomi Redmi Note 14 оснащен мощным процессором MediaTek Helio G99 Ultra, что обеспечивает быструю и плавную работу устройства. Смартфон также имеет большой объем оперативной памяти LPDDR4X, что позволяет ему легко справляться с многозадачностью и запускать требовательные приложения. ", z));
        z = UUID.randomUUID();
        articles.put(z, new Article("Смартфон Samsung", "Смартфон Samsung Galaxy S24 Ultra обладает 6.8-дюймовым дисплеем, который сконструирован на основе матрицы Dynamic AMOLED 2X. Она корректирует частоту обновления в соответствии с динамикой контента. Покрытие Corning Gorilla Armor не допускает образования сколов и царапин. Энергии аккумулятора Смартфона достаточно для 95-часового прослушивания треков. Хранение файлов производится во встроенной памяти объемом 256 ГБ. ", z));
        z = UUID.randomUUID();
        articles.put(z, new Article("Смартфон POCO", "Смартфон имеет емкий аккумулятор на 6000 мАч, что обеспечивает длительное время работы без подзарядки. POCO X7 Pro также поддерживает быструю зарядку мощностью 90 Вт, что позволяет быстро восстановить заряд батареи. ", z));
        z = UUID.randomUUID();
        articles.put(z, new Article("Смартфон HONOR", "Оптическая стабилизация позволяет получать четкое изображение в движении или при недостаточном освещении, обеспечивая непревзойденное качество фото и видео. Два динамика и режим увеличения громкости на 300% создают объемное и насыщенное звучание. ", z));
    }

}