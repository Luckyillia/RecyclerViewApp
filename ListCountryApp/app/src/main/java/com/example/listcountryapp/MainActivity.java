package com.example.listcountryapp;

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
        RecyclerView countryRecyclerView = findViewById(R.id.countryRecyclerView);

        // 2. Przygotuj źródło danych
        List<Country> country = new ArrayList<>();
        country.add(new Country("Kijów", 839));
        country.add(new Country("Zaporoże", 331));
        country.add(new Country("Lwów", 182.01));
        country.add(new Country("Odessa", 162.4));
        country.add(new Country("Dniepr", 405));
        country.add(new Country("Charków", 350));
        country.add(new Country("Donieck", 385));
        country.add(new Country("Łuck", 42));
        country.add(new Country("Winnica", 61));
        country.add(new Country("Symferopol", 107));
        country.add(new Country("Mariupol", 166));
        country.add(new Country("Makiejewka", 425));
        country.add(new Country("Krzywy Róg", 430));
        country.add(new Country("Sewastopol", 864));
        country.add(new Country("Ługańsk", 285));
        country.add(new Country("Mykołajów", 260));
        country.add(new Country("Chmielnicki", 86));
        country.add(new Country("Chersonia", 69));
        country.add(new Country("Połtawa", 104));
        country.add(new Country("Czerkaski", 69));
        country.add(new Country("Czernihów", 79));
        country.add(new Country("Żytomierz", 65));
        country.add(new Country("Sumy", 145));
        // ... dodaj więcej użytkowników

        // 3. Stwórz Adapter i przekaż mu dane
        CountryAdapter adapter = new CountryAdapter(country);

        // 4. Ustaw Adapter i LayoutManager dla RecyclerView
        countryRecyclerView.setAdapter(adapter);
        countryRecyclerView.setLayoutManager(new LinearLayoutManager(this));
    }
}