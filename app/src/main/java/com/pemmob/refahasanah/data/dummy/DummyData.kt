package com.pemmob.refahasanah.data.dummy

import com.pemmob.refahasanah.data.model.Category
import com.pemmob.refahasanah.data.model.Product

object DummyData {
    val categories = listOf (
        Category(id = 1, name = "Makanan", description = "Aneka Makanan Lokal", products_count = 5),
        Category(id = 2, name = "Minuman", description = "Minuman Segar", products_count = 5),
        Category(id = 3, name = "Kerajinan", description = "Kerajinan Tangan", products_count = 5),
    )
    val products = listOf(
        // Makanan
        Product(id = 1, category_id = 1, category = categories[0], name = "Keripik Pisang", description = "Keripik pisang", price = 25000.0, stock = 50, img = "dummy_product"),
        Product(id = 2, category_id = 1, category = categories[0], name = "Pisang", description = "Pisang asli Bojonegoro", price = 30000.0, stock = 30, img = "dummy_product"),
        Product(id = 3, category_id = 1, category = categories[0], name = "Sate Sapi", description = "Sate daging sapi", price = 35000.0, stock = 40, img = "dummy_product"),
        Product(id = 4, category_id = 1, category = categories[0], name = "Soto", description = "Soto khas", price = 27500.0, stock = 60, img = "dummy_product"),
        Product(id = 5, category_id = 1, category = categories[0], name = "Salad", description = "Salad buah sehat", price = 22500.0, stock = 60, img = "dummy_product"),

        // Minuman
        Product(id = 6, category_id = 2, category = categories[1], name = "Es Jeruk", description = "Segar dan nikmat", price = 10000.0, stock = 100, img = "dummy_product"),
        Product(id = 7, category_id = 2, category = categories[1], name = "Es Teh", description = "Teh manis segar", price = 7500.0, stock = 50, img = "dummy_product"),
        Product(id = 8, category_id = 2, category = categories[1], name = "Kopi Susu", description = "Kopi susu", price = 25000.0, stock = 30, img = "dummy_product"),
        Product(id = 9, category_id = 2, category = categories[1], name = "Teh Botol", description = "Teh botol", price = 15000.0, stock = 40,img = "dummy_product"),
        Product(id = 10, category_id = 2, category = categories[1], name = "Susu", description = "Susu murni", price = 25000.0, stock = 30, img = "dummy_product"),

        // Kerajinan
        Product(id = 11, category_id = 3, category = categories[2], name = "Batik Purbalingga", description = "Batik motif", price = 150000.0, stock = 15, img = "dummy_product"),
        Product(id = 12, category_id = 3, category = categories[2], name = "Anyaman Bambu", description = "Anyaman khas", price = 45000.0, stock = 25, img = "dummy_product"),
        Product(id = 13, category_id = 3, category = categories[2], name = "Tas Elegan", description = "Tas lokal", price = 250000.0, stock = 30, img = "dummy_product"),
        Product(id = 14, category_id = 3, category = categories[2], name = "Bantal Batik", description = "Bantal khas", price = 50000.0, stock = 15, img = "dummy_product"),
        Product(id = 15, category_id = 3, category = categories[2], name = "Tas Batik", description = "Tas motif batik", price = 65000.0, stock = 5, img = "dummy_product")

    )
}