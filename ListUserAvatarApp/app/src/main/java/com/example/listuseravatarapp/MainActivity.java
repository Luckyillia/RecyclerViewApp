package com.example.listuseravatarapp;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import android.os.Bundle;
import java.util.ArrayList;
import java.util.List;

public class MainActivity extends AppCompatActivity {

    private RecyclerView usersRecyclerView;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // 1. Znajdź RecyclerView w layoucie
        usersRecyclerView = findViewById(R.id.usersRecyclerView);

        // 2. Przygotuj źródło danych
        List<User> users = new ArrayList<>();
        users.add(new User("Jan", "Kowalski", R.drawable.one));
        users.add(new User("Anna", "Nowak", R.drawable.two));
        users.add(new User("Piotr", "Zielinski", R.drawable.three));
        users.add(new User("Kasia", "Wojciechowska", R.drawable.four));
        users.add(new User("Marek", "Kaczmarek", R.drawable.five));
        users.add(new User("Lena", "Szymanska", R.drawable.six));
        users.add(new User("Tomasz", "Lewandowski", R.drawable.seven));
        users.add(new User("Agnieszka", "Duda", R.drawable.eight));
        users.add(new User("Robert", "Pietrzak", R.drawable.nine));
        users.add(new User("Magda", "Jankowska", R.drawable.ten));
        // ... dodaj więcej użytkowników

        // 3. Stwórz Adapter i przekaż mu dane
        UserAdapter adapter = new UserAdapter(users);

        // 4. Ustaw Adapter i LayoutManager dla RecyclerView
        usersRecyclerView.setAdapter(adapter);
        usersRecyclerView.setLayoutManager(new LinearLayoutManager(this));
    }
}