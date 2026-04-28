package com.example.my;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.*;
import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {

    RecyclerView recyclerView;
    ArrayList<Movie> movies;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        recyclerView = findViewById(R.id.recyclerView);
        movies = new ArrayList<>();

        movies.add(new Movie(
                "Мстители",
                "Зал 1",
                R.drawable.avengers,
                "Команда супергероев объединяется, чтобы остановить могущественного врага, угрожающего уничтожить Землю. Их ждут эпические битвы, сложные решения и проверка дружбы.",
                8.5));

        movies.add(new Movie(
                "Бэтмен",
                "Зал 2",
                R.drawable.batman,
                "Темный рыцарь Готэма продолжает борьбу с преступностью. В этот раз ему предстоит столкнуться с загадочным врагом, который держит город в страхе.",
                8.2));

        movies.add(new Movie(
                "Интерстеллар",
                "Зал 3",
                R.drawable.interstellar,
                "Группа исследователей отправляется в космос, чтобы найти новый дом для человечества. Их ждут путешествия через черные дыры и испытания временем.",
                8.6));

        movies.add(new Movie(
                "Джокер",
                "Зал 1",
                R.drawable.joker,
                "История становления одного из самых известных злодеев. Психологическая драма о человеке, которого общество отвергло.",
                8.4));

        movies.add(new Movie(
                "Человек-паук",
                "Зал 2",
                R.drawable.spiderman,
                "Обычный парень получает сверхспособности и становится героем. Но с силой приходит и большая ответственность.",
                8.1));
        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        recyclerView.setAdapter(new MovieAdapter(movies, this));
    }
}