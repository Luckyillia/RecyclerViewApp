package com.example.listproductapp;

import android.os.Bundle;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;
import java.util.List;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // 1. Znajdź RecyclerView w layoucie
        RecyclerView productRecyclerView = findViewById(R.id.productRecyclerView);

        // 2. Przygotuj źródło danych
        List<Product> products = new ArrayList<>();
        products.add(new Product("Laptop Dell XPS 15", 5499.99));
        products.add(new Product("iPhone 15 Pro", 4999.00));
        products.add(new Product("Samsung Galaxy S24", 3799.00));
        products.add(new Product("Słuchawki Sony WH-1000XM5", 1299.00));
        products.add(new Product("Klawiatura mechaniczna Logitech", 449.99));
        products.add(new Product("Mysz bezprzewodowa Razer", 299.00));
        products.add(new Product("Monitor LG 27 cali 4K", 1899.00));
        products.add(new Product("Tablet iPad Air", 2899.00));
        products.add(new Product("Smartwatch Apple Watch", 1799.00));
        products.add(new Product("Drukarka HP LaserJet", 899.00));
        products.add(new Product("Kamera GoPro Hero 12", 1999.00));
        products.add(new Product("Konsola PlayStation 5", 2499.00));
        products.add(new Product("Xbox Series X", 2399.00));
        products.add(new Product("Dysk SSD Samsung 1TB", 399.00));
        products.add(new Product("Pendrive Kingston 128GB", 49.99));
        products.add(new Product("Router WiFi TP-Link", 249.00));
        products.add(new Product("Powerbank Xiaomi 20000mAh", 129.00));
        products.add(new Product("Kabel HDMI 2.1", 39.99));
        products.add(new Product("Ładowarka USB-C 65W", 89.00));
        products.add(new Product("Etui na laptop 15 cali", 79.00));
        products.add(new Product("Mikrofon USB Blue Yeti", 549.00));
        products.add(new Product("Webcam Logitech 4K", 699.00));
        products.add(new Product("Głośnik Bluetooth JBL", 349.00));
        // ... dodaj więcej użytkowników

        // 3. Stwórz Adapter i przekaż mu dane
        ProductAdapter adapter = new ProductAdapter(products);

        // 4. Ustaw Adapter i LayoutManager dla RecyclerView
        productRecyclerView.setAdapter(adapter);
        productRecyclerView.setLayoutManager(new LinearLayoutManager(this));
    }
}